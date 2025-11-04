package br.com.universidade.oficina.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DiagnosticoRequest {
    private String problema;
    private List<OficinaResumo> oficinas;

    @Getter
    @Setter
    public static class OficinaResumo {
        private Long id;
        private String nome;
        private String especialidade;
        private String descricao;

    }
}
