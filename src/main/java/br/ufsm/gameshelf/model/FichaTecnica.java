package br.ufsm.gameshelf.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Embeddable
public class FichaTecnica {

    @NotBlank(message = "A desenvolvedora é obrigatória")
    @Size(max = 100, message = "A desenvolvedora deve ter no máximo 100 caracteres")
    private String desenvolvedora;

    @NotBlank(message = "A publicadora é obrigatória")
    @Size(max = 100, message = "A publicadora deve ter no máximo 100 caracteres")
    private String publicadora;

    public FichaTecnica() {
    }

    public FichaTecnica(String desenvolvedora, String publicadora) {
        this.desenvolvedora = desenvolvedora;
        this.publicadora = publicadora;
    }

    public String getDesenvolvedora() {
        return desenvolvedora;
    }

    public void setDesenvolvedora(String desenvolvedora) {
        this.desenvolvedora = desenvolvedora;
    }

    public String getPublicadora() {
        return publicadora;
    }

    public void setPublicadora(String publicadora) {
        this.publicadora = publicadora;
    }
}
