package br.com.universidade.oficina.model;

// TO DO: adicionar as anotações JPA (@Entity, @Table) e configurar índice "idx_carro_oficina_id" em oficina_id
// TO DO: declarar os campos:
//   - Long id (@Id, @GeneratedValue(strategy = GenerationType.IDENTITY))
//   - String marca (@NotBlank)
//   - String modelo (@NotBlank)
//   - Integer ano
//   - String problema
//   - String diagnostico
// TO DO: mapear a associação N:1 com Oficina (@ManyToOne(fetch = LAZY, optional = true) + @JoinColumn(name = "oficina_id"))
// TO DO: gerar getters e setters para todos os campos

// importações ficarão necessárias após implementação
// import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
// import javax.persistence.*;
// import javax.validation.constraints.NotBlank;

public class Carro {
    // TO DO: implementar atributos, construtores, getters e setters
}
