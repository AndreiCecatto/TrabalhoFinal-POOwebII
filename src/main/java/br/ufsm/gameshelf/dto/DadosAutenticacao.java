package br.ufsm.gameshelf.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public class DadosAutenticacao {

    @Schema(description = "Login do usuário", example = "admin")
    @NotBlank(message = "O login é obrigatório")
    private String login;

    @Schema(description = "Senha do usuário", example = "admin123")
    @NotBlank(message = "A senha é obrigatória")
    private String senha;

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
