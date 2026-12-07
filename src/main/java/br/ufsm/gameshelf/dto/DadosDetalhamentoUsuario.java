package br.ufsm.gameshelf.dto;

import br.ufsm.gameshelf.model.Usuario;
import io.swagger.v3.oas.annotations.media.Schema;

public class DadosDetalhamentoUsuario {

    @Schema(description = "Identificador do usuário", example = "1")
    private Long id;

    @Schema(description = "Login do usuário", example = "admin")
    private String login;

    @Schema(description = "Nome do usuário", example = "Administrador")
    private String nome;

    @Schema(description = "Email do usuário", example = "admin@gameshelf.com")
    private String email;

    @Schema(description = "Permissão do usuário", example = "ROLE_ADMIN")
    private String permissao;

    public DadosDetalhamentoUsuario(Usuario usuario) {
        this.id = usuario.getId();
        this.login = usuario.getLogin();
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
        this.permissao = usuario.getPermissao();
    }

    public Long getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getPermissao() {
        return permissao;
    }
}
