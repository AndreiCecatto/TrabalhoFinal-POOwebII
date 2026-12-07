package br.ufsm.gameshelf.service;

import br.ufsm.gameshelf.dto.DadosCadastroUsuario;
import br.ufsm.gameshelf.dto.DadosDetalhamentoUsuario;
import br.ufsm.gameshelf.infra.EntidadeNaoEncontradaException;
import br.ufsm.gameshelf.infra.RegraDeNegocioException;
import br.ufsm.gameshelf.model.Usuario;
import br.ufsm.gameshelf.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public DadosDetalhamentoUsuario cadastrar(DadosCadastroUsuario dados) {
        if (this.usuarioRepository.existsByLogin(dados.getLogin())) {
            throw new RegraDeNegocioException("Login já cadastrado");
        }

        if (this.usuarioRepository.existsByEmail(dados.getEmail())) {
            throw new RegraDeNegocioException("Email já cadastrado");
        }

        Usuario usuario = new Usuario(
                dados.getLogin(),
                this.passwordEncoder.encode(dados.getSenha()),
                dados.getNome(),
                dados.getEmail(),
                "ROLE_USER"
        );

        this.usuarioRepository.save(usuario);
        return new DadosDetalhamentoUsuario(usuario);
    }

    @Transactional(readOnly = true)
    public List<DadosDetalhamentoUsuario> listar() {
        return this.usuarioRepository.findAll()
                .stream()
                .map(DadosDetalhamentoUsuario::new)
                .toList();
    }

    @Transactional(readOnly = true)
    public DadosDetalhamentoUsuario detalhar(Long id) {
        return new DadosDetalhamentoUsuario(buscarEntidade(id));
    }

    public Usuario buscarEntidade(Long id) {
        return this.usuarioRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Usuário não encontrado"));
    }
}
