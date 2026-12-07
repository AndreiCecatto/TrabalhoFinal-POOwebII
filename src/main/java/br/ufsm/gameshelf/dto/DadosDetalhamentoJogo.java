package br.ufsm.gameshelf.dto;

import br.ufsm.gameshelf.model.FichaTecnica;
import br.ufsm.gameshelf.model.Jogo;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

public class DadosDetalhamentoJogo {

    @Schema(description = "Identificador interno", example = "1")
    private Long id;

    @Schema(description = "Identificador público", example = "5c3a6f38-7a0b-4f8a-9d6e-2f7e8c1a4b90")
    private UUID uuid;

    @Schema(description = "Título do jogo", example = "Hollow Knight")
    private String titulo;

    @Schema(description = "Plataforma", example = "PC")
    private String plataforma;

    @Schema(description = "Gênero", example = "Metroidvania")
    private String genero;

    @Schema(description = "Ano de lançamento", example = "2017")
    private Integer anoLancamento;

    @Schema(description = "Desenvolvedora e publicadora")
    private FichaTecnica fichaTecnica;

    @Schema(description = "Média das notas", example = "4.5")
    private Double notaMedia;

    @Schema(description = "Quantidade de avaliações", example = "2")
    private Long totalAvaliacoes;

    public DadosDetalhamentoJogo(Jogo jogo, Double notaMedia, Long totalAvaliacoes) {
        this.id = jogo.getId();
        this.uuid = jogo.getUuid();
        this.titulo = jogo.getTitulo();
        this.plataforma = jogo.getPlataforma();
        this.genero = jogo.getGenero();
        this.anoLancamento = jogo.getAnoLancamento();
        this.fichaTecnica = jogo.getFichaTecnica();
        this.notaMedia = notaMedia;
        this.totalAvaliacoes = totalAvaliacoes;
    }

    public Long getId() {
        return id;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public String getGenero() {
        return genero;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public FichaTecnica getFichaTecnica() {
        return fichaTecnica;
    }

    public Double getNotaMedia() {
        return notaMedia;
    }

    public Long getTotalAvaliacoes() {
        return totalAvaliacoes;
    }
}
