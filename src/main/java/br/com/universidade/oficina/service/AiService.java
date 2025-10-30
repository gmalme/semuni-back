package br.com.universidade.oficina.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class AiService {

    @Value("${openai.api.key}")
    private String openAiApiKey;

    // endpoint oficial atual da Responses API
    private static final String OPENAI_URL = "https://api.openai.com/v1/responses";

    public String sugerirDiagnostico(String problema) {
        // Prompt que vamos mandar pro modelo:
        // Você pode ajustar o tom e as regras (máximo de linhas, focar em carro, etc.)
        Map<String, Object> requestBody = getStringObjectMap(problema);

        // Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openAiApiKey); // Authorization: Bearer ...

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<Map> response = restTemplate.exchange(
                OPENAI_URL,
                HttpMethod.POST,
                entity,
                Map.class
        );

        /*
          A Responses API retorna algo como:
          {
            "output": [
              {
                "content": [
                  { "type": "output_text", "text": "texto da resposta..." }
                ]
              }
            ],
            ...
          }

          Vamos extrair o texto principal.
        */
        try {
            Object outputObj = response.getBody().get("output");
            if (outputObj instanceof java.util.List) {
                java.util.List<?> outputList = (java.util.List<?>) outputObj;
                if (!outputList.isEmpty()) {
                    Object firstOutput = outputList.get(0);
                    if (firstOutput instanceof Map) {
                        Object contentObj = ((Map<?, ?>) firstOutput).get("content");
                        if (contentObj instanceof java.util.List) {
                            java.util.List<?> contentList = (java.util.List<?>) contentObj;
                            if (!contentList.isEmpty()) {
                                Object firstContent = contentList.get(0);
                                if (firstContent instanceof Map) {
                                    Object text = ((Map<?, ?>) firstContent).get("text");
                                    if (text != null) {
                                        String respostaIA = text.toString();

                                        // Sanitize final opcional:
                                        // corta se por acaso vier gigante:
                                        if (respostaIA.length() > 4000) {
                                            respostaIA = respostaIA.substring(0, 4000) +
                                                    "\n...\n[resposta truncada]";
                                        }

                                        return respostaIA;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Falha ao interpretar resposta da OpenAI: " + e.getMessage());
        }

        return "Não foi possível gerar uma sugestão automática.";
    }

    private static Map<String, Object> getStringObjectMap(String problema) {
        String prompt = "Você é um mecânico automotivo experiente.    " +
                "    Eu vou te descrever um problema relatado pelo dono do carro.   " +
                "    Você deve sugerir causas prováveis, hipóteses de diagnóstico e próximos passos para investigação técnica.             Seja objetivo e não assuma que já confirmou nada.         " +
                "    Use linguagem que um aluno de mecânica automotiva entenderia.         " +
                "    Limite a resposta a no máximo ~500 linhas de texto.          " +
                "    Problema relatado:"
             + problema;

        // Monta o body esperado pela Responses API
        Map<String, Object> requestBody = Map.of(
                "model", "gpt-4o-mini", // você pode trocar pro modelo que estiver usando na sua conta
                "input", prompt,
                // controlar tamanho da resposta (tokens ~ "linhas"). 800 tokens já é bastante.
                "max_output_tokens", 800
        );
        return requestBody;
    }
}
