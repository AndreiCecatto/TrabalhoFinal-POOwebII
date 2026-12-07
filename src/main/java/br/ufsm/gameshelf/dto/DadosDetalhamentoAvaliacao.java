package br.ufsm.gameshelf.dto;

import br.ufsm.gameshelf.model.Avaliacao;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.UUID;

public class DadosDetalhamentoAvaliacao {

    @Schema(description = "Identificador interno da avaliação", example = "1")
    private Long id;

    @Schema(description = "Identificador público da avaliação", example = "9b1c7a6e-2f0d-4b3a-8c1e-5d6f7a8b9c0d")
    private UUID uuid;

    @Schema(description = "Nota de 1 a 5", example = "5")
    private Integer nota;

    @Schema(description = "Comentário", example = "Jogo incrível!")
    private String comentario;

    @Schema(description = "Data da avaliação", example = "2026-12-05T10:30:00")
    private LocalDateTime data;

    @Schema(description = "Login de quem avaliou", example = "player")
    private String usuarioLogin;

    @Schema(description = "Nome de quem avaliou", example = "Jogador")
    private String usuarioNome;

    @Schema(description = "Identificador do jogo", example = "1")
    private Long jogoId;

    @Schema(description = "Título do jogo", example = "Hollow Knight")
    private String jogoTitulo;

    public DadosDetalhamentoAvaliacao(Avaliacao avaliacao) {
        this.id = avaliacao.getId();
        this.uuid = avaliacao.getUuid();
        this.nota = avaliacao.getNota();
        this.comentario = avaliacao.getComentario();
        this.data = avaliacao.getData();
        this.usuarioLogin = avaliacao.getUsuario().getLogin();
        this.usuarioNome = avaliacao.getUsuario().getNome();
        this.jogoId = avaliacao.getJogo().getId();
        this.jogoTitulo = avaliacao.getJogo().getTitulo();
    }

    public Long getId() {
        return id;
    }

    public UUID getUuid() {
        return uuid;
    }

    public Integer getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }

    public LocalDateTime getData() {
        return data;
    }

    public String getUsuarioLogin() {
        return usuarioLogin;
    }

    public String getUsuarioNome() {
        return usuarioNome;
    }

    public Long getJogoId() {
        return jogoId;
    }

    public String getJogoTitulo() {
        return jogoTitulo;
    }
}
