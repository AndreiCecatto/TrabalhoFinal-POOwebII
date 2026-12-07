package br.ufsm.gameshelf.infra;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Erro de validação de um campo")
public class ErroValidacao {

    @Schema(description = "Nome do campo inválido", example = "email")
    private String campo;

    @Schema(description = "Mensagem de validação", example = "Email inválido")
    private String mensagem;

    public ErroValidacao(String campo, String mensagem) {
        this.campo = campo;
        this.mensagem = mensagem;
    }

    public String getCampo() {
        return campo;
    }

    public String getMensagem() {
        return mensagem;
    }
}
