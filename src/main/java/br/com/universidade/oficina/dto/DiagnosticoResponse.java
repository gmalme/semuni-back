package br.com.universidade.oficina.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DiagnosticoResponse {
    private String diagnosticoCurto;
    private Long melhorOficinaId;

    public DiagnosticoResponse() {}
    public DiagnosticoResponse(String diagnosticoCurto, Long melhorOficinaId) {
        this.diagnosticoCurto = diagnosticoCurto;
        this.melhorOficinaId = melhorOficinaId;
    }
    // getters/setters
}
