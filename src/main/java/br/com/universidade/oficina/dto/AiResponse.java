package br.com.universidade.oficina.dto;

public class AiResponse {
    private String diagnosticoSugerido;

    public AiResponse(String diagnosticoSugerido) {
        this.diagnosticoSugerido = diagnosticoSugerido;
    }

    public String getDiagnosticoSugerido() {
        return diagnosticoSugerido;
    }

    public void setDiagnosticoSugerido(String diagnosticoSugerido) {
        this.diagnosticoSugerido = diagnosticoSugerido;
    }
}
