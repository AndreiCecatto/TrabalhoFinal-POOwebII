package br.ufsm.gameshelf.controller;

import br.ufsm.gameshelf.dto.DadosAtualizacaoJogo;
import br.ufsm.gameshelf.dto.DadosAtualizacaoParcialJogo;
import br.ufsm.gameshelf.dto.DadosCadastroAvaliacao;
import br.ufsm.gameshelf.dto.DadosCadastroJogo;
import br.ufsm.gameshelf.dto.DadosDetalhamentoAvaliacao;
import br.ufsm.gameshelf.dto.DadosDetalhamentoJogo;
import br.ufsm.gameshelf.dto.DadosListagemJogo;
import br.ufsm.gameshelf.model.Usuario;
import br.ufsm.gameshelf.service.AvaliacaoService;
import br.ufsm.gameshelf.service.JogoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/jogos")
@Tag(name = "Jogos", description = "Catálogo de jogos")
public class JogoController {

    private final JogoService jogoService;
    private final AvaliacaoService avaliacaoService;

    public JogoController(JogoService jogoService, AvaliacaoService avaliacaoService) {
        this.jogoService = jogoService;
        this.avaliacaoService = avaliacaoService;
    }

    @GetMapping
    @SecurityRequirements
    @Operation(summary = "Lista os jogos", description = "Lista todos os jogos. É possível filtrar por título ou plataforma.")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    public ResponseEntity<List<DadosListagemJogo>> listar(
            @Parameter(description = "Trecho do título do jogo", example = "Hollow")
            @RequestParam(required = false) String titulo,
            @Parameter(description = "Plataforma do jogo", example = "PC")
            @RequestParam(required = false) String plataforma) {
        return ResponseEntity.ok(this.jogoService.listar(titulo, plataforma));
    }

    @GetMapping("/{id}")
    @SecurityRequirements
    @Operation(summary = "Busca um jogo pelo ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogo encontrado"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado")
    })
    public ResponseEntity<DadosDetalhamentoJogo> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(this.jogoService.detalhar(id));
    }

    @GetMapping("/uuid/{uuid}")
    @SecurityRequirements
    @Operation(summary = "Busca um jogo pelo UUID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogo encontrado"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado")
    })
    public ResponseEntity<DadosDetalhamentoJogo> detalharPorUuid(@PathVariable UUID uuid) {
        return ResponseEntity.ok(this.jogoService.detalharPorUuid(uuid));
    }

    @PostMapping
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Cadastra um jogo", description = "Endpoint disponível apenas para usuários com perfil ROLE_ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Jogo cadastrado"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "403", description = "Usuário sem permissão"),
            @ApiResponse(responseCode = "409", description = "Jogo já cadastrado")
    })
    public ResponseEntity<DadosDetalhamentoJogo> cadastrar(@RequestBody @Valid DadosCadastroJogo dados,UriComponentsBuilder uriBuilder) {
        DadosDetalhamentoJogo jogo = this.jogoService.cadastrar(dados);
        URI uri = uriBuilder.path("/jogos/{id}").buildAndExpand(jogo.getId()).toUri();
        return ResponseEntity.created(uri).body(jogo);
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Atualiza um jogo", description = "Atualiza todos os dados do jogo. Disponível apenas para ROLE_ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogo atualizado"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "403", description = "Usuário sem permissão"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado"),
            @ApiResponse(responseCode = "409", description = "Jogo já cadastrado")
    })
    public ResponseEntity<DadosDetalhamentoJogo> atualizar(@PathVariable Long id, @RequestBody @Valid DadosAtualizacaoJogo dados) {
        return ResponseEntity.ok(this.jogoService.atualizar(id, dados));
    }

    @PatchMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Atualiza parcialmente um jogo", description = "Atualiza apenas os campos enviados. Disponível apenas para ROLE_ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Jogo atualizado"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "403", description = "Usuário sem permissão"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado"),
            @ApiResponse(responseCode = "409", description = "Jogo já cadastrado")
    })
    public ResponseEntity<DadosDetalhamentoJogo> atualizarParcial(@PathVariable Long id, @RequestBody @Valid DadosAtualizacaoParcialJogo dados) {
        return ResponseEntity.ok(this.jogoService.atualizarParcial(id, dados));
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Exclui um jogo", description = "Remove o jogo e suas avaliações. Disponível apenas para ROLE_ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Jogo excluído"),
            @ApiResponse(responseCode = "403", description = "Usuário sem permissão"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado")
    })
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        this.jogoService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/avaliacoes")
    @SecurityRequirements
    @Operation(summary = "Lista as avaliações de um jogo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Avaliações retornadas"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado")
    })
    public ResponseEntity<List<DadosDetalhamentoAvaliacao>> listarAvaliacoes(@PathVariable Long id) {
        return ResponseEntity.ok(this.avaliacaoService.listarPorJogo(id));
    }

    @PostMapping("/{id}/avaliacoes")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Avalia um jogo", description = "Cada usuário pode avaliar o mesmo jogo apenas uma vez.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Avaliação criada"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido"),
            @ApiResponse(responseCode = "404", description = "Jogo não encontrado"),
            @ApiResponse(responseCode = "409", description = "Usuário já avaliou este jogo")
    })
    public ResponseEntity<DadosDetalhamentoAvaliacao> avaliar(@PathVariable Long id,
                                                              @RequestBody @Valid DadosCadastroAvaliacao dados,
                                                              @AuthenticationPrincipal Usuario usuario,
                                                              UriComponentsBuilder uriBuilder) {
        DadosDetalhamentoAvaliacao avaliacao = this.avaliacaoService.cadastrar(id, dados, usuario);
        URI uri = uriBuilder.path("/avaliacoes/{id}").buildAndExpand(avaliacao.getId()).toUri();
        return ResponseEntity.created(uri).body(avaliacao);
    }
}
