package br.ufsm.gameshelf.controller;

import br.ufsm.gameshelf.dto.DadosDetalhamentoUsuario;
import br.ufsm.gameshelf.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@Tag(name = "Usuários", description = "Consultas administrativas de usuários")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Lista os usuários", description = "Endpoint disponível apenas para ROLE_ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuários retornados"),
            @ApiResponse(responseCode = "403", description = "Usuário sem permissão")
    })
    public ResponseEntity<List<DadosDetalhamentoUsuario>> listar() {
        return ResponseEntity.ok(this.usuarioService.listar());
    }

    @GetMapping("/{id}")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Busca um usuário pelo ID", description = "Endpoint disponível apenas para ROLE_ADMIN.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário encontrado"),
            @ApiResponse(responseCode = "403", description = "Usuário sem permissão"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    public ResponseEntity<DadosDetalhamentoUsuario> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(this.usuarioService.detalhar(id));
    }
}
