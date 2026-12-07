package br.ufsm.gameshelf.infra;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "GameShelf API",
                version = "1.0",
                description = "API REST para catálogo e avaliação de jogos, desenvolvida para a disciplina de POO para Web.",
                contact = @Contact(name = "GameShelf")
        ),
        servers = @Server(url = "/gameshelf", description = "Servidor local"),
        security = @SecurityRequirement(name = "bearer-key")
)
@SecurityScheme(
        name = "bearer-key",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        description = "Informe o token retornado pelo endpoint /auth/login"
)
public class OpenApiConfig {
}
