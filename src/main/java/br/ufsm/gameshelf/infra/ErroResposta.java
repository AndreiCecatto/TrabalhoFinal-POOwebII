package br.ufsm.gameshelf.infra;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Resposta padrão de erro da API")
public class ErroResposta {

    @Schema(description = "Resumo do erro", example = "Recurso não encontrado")
    private String erro;

    @Schema(description = "Detalhe do erro", example = "Jogo não encontrado")
    private String mensagem;

    @Schema(description = "Momento em que o erro ocorreu", example = "2026-12-05T10:30:00")
    private LocalDateTime timestamp;

    public ErroResposta(String erro, String mensagem) {
        this.erro = erro;
        this.mensagem = mensagem;
        this.timestamp = LocalDateTime.now();
    }

    public String getErro() {
        return erro;
    }

    public String getMensagem() {
        return mensagem;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
