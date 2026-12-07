package br.ufsm.gameshelf.service;

import br.ufsm.gameshelf.dto.DadosAtualizacaoAvaliacao;
import br.ufsm.gameshelf.dto.DadosCadastroAvaliacao;
import br.ufsm.gameshelf.dto.DadosDetalhamentoAvaliacao;
import br.ufsm.gameshelf.infra.AcessoNegadoException;
import br.ufsm.gameshelf.infra.EntidadeNaoEncontradaException;
import br.ufsm.gameshelf.infra.RegraDeNegocioException;
import br.ufsm.gameshelf.model.Avaliacao;
import br.ufsm.gameshelf.model.Jogo;
import br.ufsm.gameshelf.model.Usuario;
import br.ufsm.gameshelf.repository.AvaliacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AvaliacaoService {

    private final AvaliacaoRepository avaliacaoRepository;
    private final JogoService jogoService;

    public AvaliacaoService(AvaliacaoRepository avaliacaoRepository, JogoService jogoService) {
        this.avaliacaoRepository = avaliacaoRepository;
        this.jogoService = jogoService;
    }

    @Transactional
    public DadosDetalhamentoAvaliacao cadastrar(Long jogoId, DadosCadastroAvaliacao dados, Usuario usuario) {
        Jogo jogo = this.jogoService.buscarEntidade(jogoId);

        if (this.avaliacaoRepository.findByJogoIdAndUsuarioId(jogoId, usuario.getId()).isPresent()) {
            throw new RegraDeNegocioException("Você já avaliou este jogo");
        }

        Avaliacao avaliacao = new Avaliacao(dados.getNota(), dados.getComentario(), usuario, jogo);
        this.avaliacaoRepository.save(avaliacao);

        return new DadosDetalhamentoAvaliacao(avaliacao);
    }

    @Transactional(readOnly = true)
    public DadosDetalhamentoAvaliacao detalhar(Long id) {
        return new DadosDetalhamentoAvaliacao(buscarEntidade(id));
    }

    @Transactional(readOnly = true)
    public List<DadosDetalhamentoAvaliacao> listarPorJogo(Long jogoId) {
        this.jogoService.buscarEntidade(jogoId);

        return this.avaliacaoRepository.findByJogoIdOrderByDataDesc(jogoId)
                .stream()
                .map(DadosDetalhamentoAvaliacao::new)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DadosDetalhamentoAvaliacao> listarDoUsuario(Usuario usuario) {
        return this.avaliacaoRepository.findByUsuarioIdOrderByDataDesc(usuario.getId())
                .stream()
                .map(DadosDetalhamentoAvaliacao::new)
                .toList();
    }

    @Transactional
    public DadosDetalhamentoAvaliacao atualizar(Long id, DadosAtualizacaoAvaliacao dados, Usuario usuario) {
        Avaliacao avaliacao = buscarEntidade(id);
        verificarPermissao(avaliacao, usuario);

        avaliacao.setNota(dados.getNota());
        avaliacao.setComentario(dados.getComentario());

        return new DadosDetalhamentoAvaliacao(avaliacao);
    }

    @Transactional
    public void excluir(Long id, Usuario usuario) {
        Avaliacao avaliacao = buscarEntidade(id);
        verificarPermissao(avaliacao, usuario);
        this.avaliacaoRepository.delete(avaliacao);
    }

    private Avaliacao buscarEntidade(Long id) {
        return this.avaliacaoRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Avaliação não encontrada"));
    }

    private void verificarPermissao(Avaliacao avaliacao, Usuario usuario) {
        boolean donoDaAvaliacao = avaliacao.getUsuario().getId().equals(usuario.getId());
        if (!donoDaAvaliacao && !usuario.isAdmin()) {
            throw new AcessoNegadoException("Você só pode alterar ou excluir suas próprias avaliações");
        }
    }
}
