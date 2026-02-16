package com.escola.boletim.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Boletim Escolar")
                        .version("1.0.0")
                        .description("API para gerenciamento de boletim escolar com alunos, avaliações e notas")
                        .contact(new Contact()
                                .name("Equipe Escola")
                                .email("contato@escola.com")))
                .servers(List.of(
                        new Server().url("http://localhost:8081").description("Servidor Local")
                ));
    }
}
