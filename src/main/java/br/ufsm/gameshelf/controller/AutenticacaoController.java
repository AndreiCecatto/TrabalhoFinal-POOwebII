package br.ufsm.gameshelf.controller;

import br.ufsm.gameshelf.dto.DadosAutenticacao;
import br.ufsm.gameshelf.dto.DadosCadastroUsuario;
import br.ufsm.gameshelf.dto.DadosDetalhamentoUsuario;
import br.ufsm.gameshelf.dto.DadosTokenJWT;
import br.ufsm.gameshelf.infra.CredenciaisInvalidasException;
import br.ufsm.gameshelf.infra.TokenServiceJWT;
import br.ufsm.gameshelf.model.Usuario;
import br.ufsm.gameshelf.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticação", description = "Cadastro, login e dados do usuário autenticado")
public class AutenticacaoController {

    private final AuthenticationManager manager;
    private final TokenServiceJWT tokenService;
    private final UsuarioService usuarioService;

    public AutenticacaoController(AuthenticationManager manager, TokenServiceJWT tokenService, UsuarioService usuarioService) {
        this.manager = manager;
        this.tokenService = tokenService;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    @SecurityRequirements
    @Operation(summary = "Efetua login", description = "Autentica o usuário e retorna um token JWT para ser usado nas demais requisições.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login realizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de login inválidos"),
            @ApiResponse(responseCode = "401", description = "Login ou senha inválidos")
    })
    public ResponseEntity<DadosTokenJWT> efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        try {
            var authenticationToken = new UsernamePasswordAuthenticationToken(dados.getLogin(), dados.getSenha());
            Authentication authentication = this.manager.authenticate(authenticationToken);
            Usuario usuario = (Usuario) authentication.getPrincipal();
            String token = this.tokenService.gerarToken(usuario);
            return ResponseEntity.ok(new DadosTokenJWT(token));
        } catch (BadCredentialsException exception) {
            throw new CredenciaisInvalidasException("Login ou senha inválidos");
        }
    }

    @PostMapping("/register")
    @SecurityRequirements
    @Operation(summary = "Cadastra um usuário", description = "Cria um novo usuário com perfil ROLE_USER.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuário cadastrado"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "409", description = "Login já cadastrado")
    })
    public ResponseEntity<DadosDetalhamentoUsuario> cadastrar(@RequestBody @Valid DadosCadastroUsuario dados,
                                                              UriComponentsBuilder uriBuilder) {
        DadosDetalhamentoUsuario usuario = this.usuarioService.cadastrar(dados);
        URI uri = uriBuilder.path("/auth/me").build().toUri();
        return ResponseEntity.created(uri).body(usuario);
    }

    @GetMapping("/me")
    @SecurityRequirement(name = "bearer-key")
    @Operation(summary = "Retorna o usuário autenticado")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário encontrado"),
            @ApiResponse(responseCode = "401", description = "Token ausente ou inválido")
    })
    public ResponseEntity<DadosDetalhamentoUsuario> meusDados(@AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(new DadosDetalhamentoUsuario(usuario));
    }
}
