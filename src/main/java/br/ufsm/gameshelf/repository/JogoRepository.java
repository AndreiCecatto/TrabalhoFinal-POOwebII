package br.ufsm.gameshelf.repository;

import br.ufsm.gameshelf.model.Jogo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JogoRepository extends JpaRepository<Jogo, Long> {

    Optional<Jogo> findByUuid(UUID uuid);

    List<Jogo> findByTituloContainingIgnoreCase(String titulo);

    List<Jogo> findByPlataformaIgnoreCase(String plataforma);

    boolean existsByTituloIgnoreCaseAndPlataformaIgnoreCase(String titulo, String plataforma);

    boolean existsByTituloIgnoreCaseAndPlataformaIgnoreCaseAndIdNot(String titulo, String plataforma, Long id);
}
