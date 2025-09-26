package br.com.aweb.sistema_manutencao.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class SolicitacaoManutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do solicitante é obrigatório")
    private String solicitante;

    @NotBlank(message = "O setor é obrigatório")
    private String setor;

    @NotBlank(message = "A descrição do problema é obrigatória")
    @Column(length = 1000)
    private String descricaoProblema;

    private LocalDateTime dataHoraSolicitacao;
    private LocalDateTime dataHoraEncerramento;

    private boolean finalizada;

    @Column(length = 2000)
    private String acaoTomada;

    @PrePersist
    public void prePersist() {
        dataHoraSolicitacao = LocalDateTime.now();
    }
}
