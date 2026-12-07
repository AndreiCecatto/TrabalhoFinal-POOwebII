package br.ufsm.gameshelf.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public class DadosTokenJWT {

    @Schema(description = "Token JWT para enviar no cabeçalho Authorization", example = "eyJhbGciOiJIUzI1NiJ9...")
    private String token;

    public DadosTokenJWT(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }
}
