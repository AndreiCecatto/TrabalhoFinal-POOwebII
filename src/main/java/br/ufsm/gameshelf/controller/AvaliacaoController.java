package br.ufsm.gameshelf.controller;

import br.ufsm.gameshelf.dto.DadosAtualizacaoAvaliacao;
import br.ufsm.gameshelf.dto.DadosDetalhamentoAvaliacao;
import br.ufsm.gameshelf.model.Usuario;
import br.ufsm.gameshelf.service.AvaliacaoService;
import io.swagger.v3.oas.annotations.Operation;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/avaliacoes")
@Tag(name = "Avaliações", description = "Avaliações dos jogos")
public class AvaliacaoController {

    private final AvaliacaoService avaliacaoService;

    public AvaliacaoController(AvaliacaoService avaliacaoService) {
        this.avaliacaoService = avaliacaoService;
    }

    @GetMapping("/{id}")
    @SecurityRequirements
    @Operation(summary = "Busca uma avaliação pelo ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Avaliação encontrada"),
            @ApiResponse(responseCode = "404", description = "Avaliação não encontrada")
    })
    public ResponseEntity<DadosDetalhamentoAvaliacao> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(this.avaliacaoService.detalhar(id));
    }

    @GetMapping("/minhas")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Lista as avaliações do usuário autenticado")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Avaliações retornadas"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido")
    })
    public ResponseEntity<List<DadosDetalhamentoAvaliacao>> minhasAvaliacoes(@AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(this.avaliacaoService.listarDoUsuario(usuario));
    }

    @PutMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Atualiza uma avaliação", description = "O usuário só pode alterar suas próprias avaliações. Administradores podem alterar qualquer uma.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Avaliação atualizada"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "403", description = "Sem permissão para alterar esta avaliação"),
            @ApiResponse(responseCode = "404", description = "Avaliação não encontrada")
    })
    public ResponseEntity<DadosDetalhamentoAvaliacao> atualizar(@PathVariable Long id,
                                                                @RequestBody @Valid DadosAtualizacaoAvaliacao dados,
                                                                @AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(this.avaliacaoService.atualizar(id, dados, usuario));
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Exclui uma avaliação", description = "O usuário só pode excluir suas próprias avaliações. Administradores podem excluir qualquer uma.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Avaliação excluída"),
            @ApiResponse(responseCode = "403", description = "Sem permissão para excluir esta avaliação"),
            @ApiResponse(responseCode = "404", description = "Avaliação não encontrada")
    })
    public ResponseEntity<Void> excluir(@PathVariable Long id,
                                        @AuthenticationPrincipal Usuario usuario) {
        this.avaliacaoService.excluir(id, usuario);
        return ResponseEntity.noContent().build();
    }
}
