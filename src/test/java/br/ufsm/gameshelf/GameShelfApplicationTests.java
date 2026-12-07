package br.ufsm.gameshelf;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class GameShelfApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void contextoCarrega() {
    }

    @Test
    void deveListarJogosSemToken() throws Exception {
        this.mockMvc.perform(get("/jogos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void deveRetornar401AoCriarJogoSemToken() throws Exception {
        this.mockMvc.perform(post("/jogos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corpoJogo("Jogo sem token")))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void deveCriarJogoComTokenAdmin() throws Exception {
        String token = obterToken("admin", "admin123");

        this.mockMvc.perform(post("/jogos")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corpoJogo("Jogo " + UUID.randomUUID())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.uuid").isString());
    }

    @Test
    void deveValidarCamposObrigatorios() throws Exception {
        String token = obterToken("admin", "admin123");

        this.mockMvc.perform(post("/jogos")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void deveImpedirJogoDuplicado() throws Exception {
        String token = obterToken("admin", "admin123");
        String corpo = corpoJogo("Jogo Duplicado " + UUID.randomUUID());

        this.mockMvc.perform(post("/jogos")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corpo))
                .andExpect(status().isCreated());

        this.mockMvc.perform(post("/jogos")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corpo))
                .andExpect(status().isConflict());
    }

    @Test
    void deveCriarAvaliacaoComoPlayer() throws Exception {
        String tokenAdmin = obterToken("admin", "admin123");
        String tokenPlayer = obterToken("player", "player123");

        MvcResult resultadoJogo = this.mockMvc.perform(post("/jogos")
                        .header("Authorization", "Bearer " + tokenAdmin)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corpoJogo("Jogo Avaliado " + UUID.randomUUID())))
                .andExpect(status().isCreated())
                .andReturn();

        JsonNode jogo = this.objectMapper.readTree(resultadoJogo.getResponse().getContentAsString());
        long jogoId = jogo.get("id").asLong();
        String corpoAvaliacao = """
                {
                  "nota": 5,
                  "comentario": "Jogo muito bom para testar a API"
                }
                """;

        this.mockMvc.perform(post("/jogos/{id}/avaliacoes", jogoId)
                        .header("Authorization", "Bearer " + tokenPlayer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corpoAvaliacao))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nota").value(5))
                .andExpect(jsonPath("$.usuarioLogin").value("player"));

        this.mockMvc.perform(post("/jogos/{id}/avaliacoes", jogoId)
                        .header("Authorization", "Bearer " + tokenPlayer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corpoAvaliacao))
                .andExpect(status().isConflict());
    }

    private String obterToken(String login, String senha) throws Exception {
        String corpo = """
                {
                  "login": "%s",
                  "senha": "%s"
                }
                """.formatted(login, senha);

        MvcResult resultado = this.mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(corpo))
                .andExpect(status().isOk())
                .andReturn();

        return this.objectMapper.readTree(resultado.getResponse().getContentAsString()).get("token").asText();
    }

    private String corpoJogo(String titulo) {
        return """
                {
                  "titulo": "%s",
                  "plataforma": "PC",
                  "genero": "Aventura",
                  "anoLancamento": 2024,
                  "fichaTecnica": {
                    "desenvolvedora": "Estúdio de Teste",
                    "publicadora": "Publicadora de Teste"
                  }
                }
                """.formatted(titulo);
    }
}
