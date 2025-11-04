package br.com.universidade.oficina.controller;

import br.com.universidade.oficina.dto.DiagnosticoRequest;
import br.com.universidade.oficina.dto.DiagnosticoResponse;
import br.com.universidade.oficina.service.AiService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/ai", produces = MediaType.APPLICATION_JSON_VALUE)
public class AiController {
    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping(path = "/diagnostico", consumes = MediaType.APPLICATION_JSON_VALUE)
    public DiagnosticoResponse diagnostico(@RequestBody DiagnosticoRequest req) {
        return aiService.gerarDiagnosticoCurtoEMelhorOficina(req);
    }
}
