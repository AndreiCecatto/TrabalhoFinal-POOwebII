package br.ufsm.gameshelf.repository;

import br.ufsm.gameshelf.model.Avaliacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {

    Optional<Avaliacao> findByUuid(UUID uuid);

    List<Avaliacao> findByJogoIdOrderByDataDesc(Long jogoId);

    List<Avaliacao> findByUsuarioIdOrderByDataDesc(Long usuarioId);

    Optional<Avaliacao> findByJogoIdAndUsuarioId(Long jogoId, Long usuarioId);

    long countByJogoId(Long jogoId);

    @Query("select avg(a.nota) from Avaliacao a where a.jogo.id = :jogoId")
    Double calcularNotaMedia(@Param("jogoId") Long jogoId);
}
