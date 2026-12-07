package br.ufsm.gameshelf.service;

import br.ufsm.gameshelf.dto.DadosAtualizacaoJogo;
import br.ufsm.gameshelf.dto.DadosAtualizacaoParcialJogo;
import br.ufsm.gameshelf.dto.DadosCadastroJogo;
import br.ufsm.gameshelf.dto.DadosDetalhamentoJogo;
import br.ufsm.gameshelf.dto.DadosListagemJogo;
import br.ufsm.gameshelf.infra.EntidadeNaoEncontradaException;
import br.ufsm.gameshelf.infra.RegraDeNegocioException;
import br.ufsm.gameshelf.model.FichaTecnica;
import br.ufsm.gameshelf.model.Jogo;
import br.ufsm.gameshelf.repository.AvaliacaoRepository;
import br.ufsm.gameshelf.repository.JogoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class JogoService {

    private final JogoRepository jogoRepository;
    private final AvaliacaoRepository avaliacaoRepository;

    public JogoService(JogoRepository jogoRepository, AvaliacaoRepository avaliacaoRepository) {
        this.jogoRepository = jogoRepository;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    @Transactional(readOnly = true)
    public List<DadosListagemJogo> listar(String titulo, String plataforma) {
        List<Jogo> jogos;

        if (titulo != null && !titulo.isBlank()) {
            jogos = this.jogoRepository.findByTituloContainingIgnoreCase(titulo);
        } else if (plataforma != null && !plataforma.isBlank()) {
            jogos = this.jogoRepository.findByPlataformaIgnoreCase(plataforma);
        } else {
            jogos = this.jogoRepository.findAll();
        }

        return jogos.stream().map(this::paraListagem).toList();
    }

    @Transactional(readOnly = true)
    public DadosDetalhamentoJogo detalhar(Long id) {
        return paraDetalhamento(buscarEntidade(id));
    }

    @Transactional(readOnly = true)
    public DadosDetalhamentoJogo detalharPorUuid(UUID uuid) {
        Jogo jogo = this.jogoRepository.findByUuid(uuid)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Jogo não encontrado"));
        return paraDetalhamento(jogo);
    }

    @Transactional
    public DadosDetalhamentoJogo cadastrar(DadosCadastroJogo dados) {
        if (this.jogoRepository.existsByTituloIgnoreCaseAndPlataformaIgnoreCase(dados.getTitulo(), dados.getPlataforma())) {
            throw new RegraDeNegocioException("Já existe um jogo com esse título nessa plataforma");
        }

        Jogo jogo = new Jogo(
                dados.getTitulo(),
                dados.getPlataforma(),
                dados.getGenero(),
                dados.getAnoLancamento(),
                dados.getFichaTecnica()
        );

        this.jogoRepository.save(jogo);
        return paraDetalhamento(jogo);
    }

    @Transactional
    public DadosDetalhamentoJogo atualizar(Long id, DadosAtualizacaoJogo dados) {
        Jogo jogo = buscarEntidade(id);

        if (this.jogoRepository.existsByTituloIgnoreCaseAndPlataformaIgnoreCaseAndIdNot(dados.getTitulo(), dados.getPlataforma(), id)) {
            throw new RegraDeNegocioException("Já existe outro jogo com esse título nessa plataforma");
        }

        jogo.setTitulo(dados.getTitulo());
        jogo.setPlataforma(dados.getPlataforma());
        jogo.setGenero(dados.getGenero());
        jogo.setAnoLancamento(dados.getAnoLancamento());
        jogo.setFichaTecnica(dados.getFichaTecnica());

        return paraDetalhamento(jogo);
    }

    @Transactional
    public DadosDetalhamentoJogo atualizarParcial(Long id, DadosAtualizacaoParcialJogo dados) {
        Jogo jogo = buscarEntidade(id);

        if (dados.getTitulo() != null && !dados.getTitulo().isBlank()) {
            jogo.setTitulo(dados.getTitulo());
        }
        if (dados.getPlataforma() != null && !dados.getPlataforma().isBlank()) {
            jogo.setPlataforma(dados.getPlataforma());
        }
        if (dados.getGenero() != null && !dados.getGenero().isBlank()) {
            jogo.setGenero(dados.getGenero());
        }
        if (dados.getAnoLancamento() != null) {
            jogo.setAnoLancamento(dados.getAnoLancamento());
        }
        if (dados.getFichaTecnica() != null) {
            jogo.setFichaTecnica(dados.getFichaTecnica());
        }

        if (this.jogoRepository.existsByTituloIgnoreCaseAndPlataformaIgnoreCaseAndIdNot(jogo.getTitulo(), jogo.getPlataforma(), id)) {
            throw new RegraDeNegocioException("Já existe outro jogo com esse título nessa plataforma");
        }

        return paraDetalhamento(jogo);
    }

    @Transactional
    public void excluir(Long id) {
        Jogo jogo = buscarEntidade(id);
        this.jogoRepository.delete(jogo);
    }

    public Jogo buscarEntidade(Long id) {
        return this.jogoRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Jogo não encontrado"));
    }

    private DadosListagemJogo paraListagem(Jogo jogo) {
        return new DadosListagemJogo(jogo, calcularNotaMedia(jogo.getId()), contarAvaliacoes(jogo.getId()));
    }

    private DadosDetalhamentoJogo paraDetalhamento(Jogo jogo) {
        return new DadosDetalhamentoJogo(jogo, calcularNotaMedia(jogo.getId()), contarAvaliacoes(jogo.getId()));
    }

    private Double calcularNotaMedia(Long jogoId) {
        Double media = this.avaliacaoRepository.calcularNotaMedia(jogoId);
        if (media == null) {
            return null;
        }
        return Math.round(media * 10.0) / 10.0;
    }

    private Long contarAvaliacoes(Long jogoId) {
        return this.avaliacaoRepository.countByJogoId(jogoId);
    }
}
