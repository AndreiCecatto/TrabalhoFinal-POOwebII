package br.ufsm.gameshelf.dto;

import br.ufsm.gameshelf.model.FichaTecnica;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class DadosAtualizacaoParcialJogo {

    @Schema(description = "Novo título do jogo", example = "Hollow Knight: Silksong")
    @Size(max = 120, message = "O título deve ter no máximo 120 caracteres")
    private String titulo;

    @Schema(description = "Nova plataforma", example = "PC")
    @Size(max = 60, message = "A plataforma deve ter no máximo 60 caracteres")
    private String plataforma;

    @Schema(description = "Novo gênero", example = "Metroidvania")
    @Size(max = 60, message = "O gênero deve ter no máximo 60 caracteres")
    private String genero;

    @Schema(description = "Novo ano de lançamento", example = "2025")
    @Min(value = 1950, message = "O ano de lançamento deve ser maior ou igual a 1950")
    @Max(value = 2100, message = "O ano de lançamento deve ser menor ou igual a 2100")
    private Integer anoLancamento;

    @Schema(description = "Nova ficha técnica")
    @Valid
    private FichaTecnica fichaTecnica;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public FichaTecnica getFichaTecnica() {
        return fichaTecnica;
    }

    public void setFichaTecnica(FichaTecnica fichaTecnica) {
        this.fichaTecnica = fichaTecnica;
    }
}
