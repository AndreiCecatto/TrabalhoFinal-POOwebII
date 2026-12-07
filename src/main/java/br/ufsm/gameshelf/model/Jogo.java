package br.ufsm.gameshelf.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "jogos")
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private UUID uuid;

    @NotBlank(message = "O título é obrigatório")
    @Size(max = 120, message = "O título deve ter no máximo 120 caracteres")
    private String titulo;

    @NotBlank(message = "A plataforma é obrigatória")
    @Size(max = 60, message = "A plataforma deve ter no máximo 60 caracteres")
    private String plataforma;

    @NotBlank(message = "O gênero é obrigatório")
    @Size(max = 60, message = "O gênero deve ter no máximo 60 caracteres")
    private String genero;

    @NotNull(message = "O ano de lançamento é obrigatório")
    @Min(value = 1950, message = "O ano de lançamento deve ser maior ou igual a 1950")
    @Max(value = 2100, message = "O ano de lançamento deve ser menor ou igual a 2100")
    @Column(name = "ano_lancamento", nullable = false)
    private Integer anoLancamento;

    @Valid
    @Embedded
    private FichaTecnica fichaTecnica;

    @OneToMany(mappedBy = "jogo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Avaliacao> avaliacoes = new ArrayList<>();

    public Jogo() {
    }

    public Jogo(String titulo, String plataforma, String genero, Integer anoLancamento, FichaTecnica fichaTecnica) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.anoLancamento = anoLancamento;
        this.fichaTecnica = fichaTecnica;
    }

    @PrePersist
    private void gerarUuid() {
        if (this.uuid == null) {
            this.uuid = UUID.randomUUID();
        }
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

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }
}
