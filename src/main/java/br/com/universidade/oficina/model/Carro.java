package br.com.universidade.oficina.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import javax.persistence.*;
import javax.validation.constraints.NotBlank;

@Entity
@Table(name = "carro", indexes = {
        @Index(name = "idx_carro_oficina_id", columnList = "oficina_id")
})
public class Carro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Marca é obrigatória")
    private String marca;

    @NotBlank(message = "Modelo é obrigatório")
    private String modelo;

    private Integer ano;
    private String problema;
    private String diagnostico;

    // >>> Associação N:1 (muitos carros pertencem a uma oficina)
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "oficina_id")
    @JsonIgnoreProperties({"carros", "hibernateLazyInitializer", "handler"})
    private Oficina oficina;

    public Carro() { }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public Integer getAno() { return ano; }
    public void setAno(Integer ano) { this.ano = ano; }
    public String getProblema() { return problema; }
    public void setProblema(String problema) { this.problema = problema; }
    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public Oficina getOficina() { return oficina; }
    public void setOficina(Oficina oficina) { this.oficina = oficina; }
}
