package br.com.universidade.oficina.service;

import br.com.universidade.oficina.dao.OficinaDAO;
import br.com.universidade.oficina.dto.DiagnosticoRequest;
import br.com.universidade.oficina.dto.DiagnosticoResponse;
import br.com.universidade.oficina.model.Oficina;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AiService {

    @Value("${openai.api.key}")
    private String openAiApiKey;

    private final OficinaDAO oficinaDAO;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public AiService(OficinaDAO oficinaDAO) {
        this.oficinaDAO = oficinaDAO;
    }

    private static final String OPENAI_URL = "https://api.openai.com/v1/responses";

    /**
     * Novo fluxo: recebe problema e (opcionalmente) a lista de oficinas do front.
     * Se não vier a lista, carrega do banco.
     * Retorna JSON estruturado: diagnosticoCurto + melhorOficinaId.
     */
    public DiagnosticoResponse gerarDiagnosticoCurtoEMelhorOficina(DiagnosticoRequest req) {
        String problema = Optional.ofNullable(req.getProblema()).orElse("").trim();
        if (problema.isEmpty()) {
            return new DiagnosticoResponse("Problema não informado.", null);
        }

        // Usa oficinas vindas do front ou carrega todas.
        List<DiagnosticoRequest.OficinaResumo> oficinasResumo =
                Optional.ofNullable(req.getOficinas())
                        .filter(list -> !list.isEmpty())
                        .orElseGet(() ->
                                oficinaDAO.findAll()
                                        .stream()
                                        .map(this::toResumo)
                                        .collect(Collectors.toList())
                        );

        String oficinasTexto = oficinasResumo.stream()
                .map(o -> String.format(Locale.ROOT,
                        "- {id: %d, nome: \"%s\"%s%s}",
                        o.getId(),
                        safe(o.getNome()),
                        o.getEspecialidade() != null ? (", especialidade: \"" + safe(o.getEspecialidade()) + "\"") : "",
                        o.getDescricao() != null ? (", descricao: \"" + safe(o.getDescricao()) + "\"") : ""))
                .collect(Collectors.joining("\n"));

        // Instruções + input
        String instruction =
                "Você é um mecânico automotivo experiente. Tarefa:\n" +
                        "1) Leia o problema relatado.\n" +
                        "2) Escreva um DIAGNÓSTICO CURTO (máx ~120 palavras, objetivo e claro).\n" +
                        "3) Escolha a MELHOR OFICINA com base na descrição/especialidade listada.\n" +
                        "4) Retorne APENAS JSON com:\n" +
                        "   {\"diagnosticoCurto\": string, \"melhorOficinaId\": number}\n";

        String input = String.format(
                "Problema: \"%s\"\n\nOficinas disponíveis:\n%s",
                problema,
                oficinasTexto
        );

        // ----- Structured Outputs (json_schema) -----
        Map<String, Object> diagnosticoField = new HashMap<>();
        diagnosticoField.put("type", "string");
        diagnosticoField.put("maxLength", 800);

        Map<String, Object> melhorOficinaField = new HashMap<>();
        melhorOficinaField.put("type", "integer");

        Map<String, Object> properties = new HashMap<>();
        properties.put("diagnosticoCurto", diagnosticoField);
        properties.put("melhorOficinaId", melhorOficinaField);

        Map<String, Object> schema = new HashMap<>();
        schema.put("type", "object");
        schema.put("additionalProperties", Boolean.FALSE);
        schema.put("properties", properties);
        schema.put("required", Arrays.asList("diagnosticoCurto", "melhorOficinaId"));

        // text.format (Responses API)
        Map<String, Object> format = new HashMap<>();
        format.put("type", "json_schema");
        format.put("name", "DiagnosticoOficina");
        format.put("schema", schema);
        format.put("strict", Boolean.TRUE);

        Map<String, Object> text = new HashMap<>();
        text.put("format", format);

        // ----- request body (Responses API) -----
        // Use "input_text" (não "text")
        List<Map<String, Object>> inputMessages = new ArrayList<>();
        Map<String, Object> usr = new HashMap<>();
        usr.put("role", "user");
        List<Map<String, Object>> contentParts = new ArrayList<>();
        Map<String, Object> textPart = new HashMap<>();
        textPart.put("type", "input_text"); // <- CORREÇÃO AQUI
        textPart.put("text", input);
        contentParts.add(textPart);
        usr.put("content", contentParts);
        inputMessages.add(usr);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "gpt-4o-mini");
        requestBody.put("instructions", instruction);
        requestBody.put("input", inputMessages);
        requestBody.put("max_output_tokens", 300);
        requestBody.put("temperature", 0.2);
        requestBody.put("text", text); // structured outputs

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openAiApiKey);

        RestTemplate restTemplate = new RestTemplate();

        try {
            ResponseEntity<String> response = restTemplate.exchange(
                    OPENAI_URL,
                    HttpMethod.POST,
                    new HttpEntity<>(requestBody, headers),
                    String.class
            );

            String responseBody = response.getBody();
            if (responseBody == null || responseBody.isEmpty()) {
                throw new IllegalStateException("Resposta vazia da OpenAI");
            }

            JsonNode root = objectMapper.readTree(responseBody);

            // 1) Tenta pegar por output_text
            String json = null;
            if (root.hasNonNull("output_text")) {
                json = root.path("output_text").asText(null);
            }

            // 2) Fallback: output[0].content[0].text
            if ((json == null || json.trim().isEmpty()) && root.has("output") && root.path("output").isArray()) {
                JsonNode firstOutput = root.path("output").path(0);
                if (firstOutput.has("content") && firstOutput.path("content").isArray()) {
                    JsonNode firstContent = firstOutput.path("content").path(0);
                    if (firstContent.hasNonNull("text")) {
                        json = firstContent.path("text").asText();
                    }
                }
            }

            if (json == null || json.trim().isEmpty()) {
                throw new IllegalStateException("Não foi possível extrair o texto da resposta da OpenAI.");
            }

            // JSON estruturado do modelo (de acordo com o schema)
            JsonNode node = objectMapper.readTree(json);
            String diagnosticoCurto = node.path("diagnosticoCurto").asText(null);
            Long melhorOficinaId = node.path("melhorOficinaId").isNumber()
                    ? node.path("melhorOficinaId").asLong()
                    : null;

            // fallback simples se o ID não existir na lista
            final Long finalMelhorOficinaId = melhorOficinaId;
            if (melhorOficinaId == null ||
                    oficinasResumo.stream().noneMatch(o -> Objects.equals(o.getId(), finalMelhorOficinaId))) {
                melhorOficinaId = oficinasResumo.stream()
                        .map(DiagnosticoRequest.OficinaResumo::getId)
                        .findFirst()
                        .orElse(null);
            }

            if (diagnosticoCurto == null || diagnosticoCurto.trim().isEmpty()) {
                diagnosticoCurto = "Não foi possível gerar um diagnóstico curto.";
            }

            return new DiagnosticoResponse(
                    truncate(diagnosticoCurto, 800),
                    melhorOficinaId
            );

        } catch (HttpClientErrorException e) {
            System.err.println("OpenAI 4xx: " + e.getResponseBodyAsString());
            return new DiagnosticoResponse(
                    "Não foi possível gerar a sugestão automática (erro 4xx da OpenAI).",
                    oficinasResumo.stream().map(DiagnosticoRequest.OficinaResumo::getId).findFirst().orElse(null)
            );
        } catch (Exception e) {
            System.err.println("Falha ao interpretar resposta da OpenAI: " + e.getMessage());
            return new DiagnosticoResponse(
                    "Não foi possível gerar a sugestão automática.",
                    oficinasResumo.stream().map(DiagnosticoRequest.OficinaResumo::getId).findFirst().orElse(null)
            );
        }
    }

    private DiagnosticoRequest.OficinaResumo toResumo(Oficina o) {
        DiagnosticoRequest.OficinaResumo r = new DiagnosticoRequest.OficinaResumo();
        r.setId(o.getId());
        r.setNome(o.getNome());
        // ajuste conforme seu modelo (reflection opcional)
        try { r.setEspecialidade((String) o.getClass().getMethod("getEspecialidade").invoke(o)); } catch (Exception ignored) {}
        try { r.setDescricao((String) o.getClass().getMethod("getDescricao").invoke(o)); } catch (Exception ignored) {}
        return r;
    }

    private static String safe(String s) {
        return s == null ? "" : s.replace("\"", "'");
    }

    private static String truncate(String s, int max) {
        return s != null && s.length() > max ? s.substring(0, max) : s;
    }
}
