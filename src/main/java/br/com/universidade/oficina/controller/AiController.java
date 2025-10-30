package br.com.universidade.oficina.controller;

import br.com.universidade.oficina.dto.AiRequest;
import br.com.universidade.oficina.dto.AiResponse;
import br.com.universidade.oficina.service.AiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:4200") // libera pro front
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/sugerir-diagnostico")
    public AiResponse sugerirDiagnostico(@RequestBody AiRequest req) {
        String sugestao = aiService.sugerirDiagnostico(req.getProblema());
        return new AiResponse(sugestao);
    }
}
