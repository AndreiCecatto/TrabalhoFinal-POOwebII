package br.ufsm.gameshelf.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DadosAtualizacaoAvaliacao {

    @Schema(description = "Nova nota de 1 a 5", example = "4")
    @NotNull(message = "A nota é obrigatória")
    @Min(value = 1, message = "A nota deve ser entre 1 e 5")
    @Max(value = 5, message = "A nota deve ser entre 1 e 5")
    private Integer nota;

    @Schema(description = "Novo comentário", example = "Bom jogo, mas o mapa poderia ser melhor.")
    @Size(max = 500, message = "O comentário deve ter no máximo 500 caracteres")
    private String comentario;

    public Integer getNota() {
        return nota;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}
