package br.ufsm.gameshelf.infra;

import br.ufsm.gameshelf.model.FichaTecnica;
import br.ufsm.gameshelf.model.Jogo;
import br.ufsm.gameshelf.model.Usuario;
import br.ufsm.gameshelf.repository.JogoRepository;
import br.ufsm.gameshelf.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final JogoRepository jogoRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, JogoRepository jogoRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.jogoRepository = jogoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        criarUsuarios();
        criarJogos();
    }

    private void criarUsuarios() {
        if (!this.usuarioRepository.existsByLogin("admin")) {
            this.usuarioRepository.save(new Usuario(
                    "admin",
                    this.passwordEncoder.encode("admin123"),
                    "Administrador",
                    "admin@gameshelf.com",
                    "ROLE_ADMIN"
            ));
        }

        if (!this.usuarioRepository.existsByLogin("player")) {
            this.usuarioRepository.save(new Usuario(
                    "player",
                    this.passwordEncoder.encode("player123"),
                    "Jogador",
                    "player@gameshelf.com",
                    "ROLE_USER"
            ));
        }
    }

    private void criarJogos() {
        if (this.jogoRepository.count() > 0) {
            return;
        }

        this.jogoRepository.save(new Jogo(
                "Hollow Knight",
                "PC",
                "Metroidvania",
                2017,
                new FichaTecnica("Team Cherry", "Team Cherry")
        ));

        this.jogoRepository.save(new Jogo(
                "The Legend of Zelda: Breath of the Wild",
                "Nintendo Switch",
                "Aventura",
                2017,
                new FichaTecnica("Nintendo EPD", "Nintendo")
        ));

        this.jogoRepository.save(new Jogo(
                "God of War",
                "PlayStation 4",
                "Ação",
                2018,
                new FichaTecnica("Santa Monica Studio", "Sony Interactive Entertainment")
        ));

        this.jogoRepository.save(new Jogo(
                "Stardew Valley",
                "PC",
                "Simulação",
                2016,
                new FichaTecnica("ConcernedApe", "ConcernedApe")
        ));
    }
}
