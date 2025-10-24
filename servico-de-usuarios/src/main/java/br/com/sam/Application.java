package br.com.sam;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.Import;

import br.com.sam.persistencia.DynamoDBConfig; // Importa nossa config do DynamoDB

// Imports para a documentação Swagger/OpenAPI
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;

@SpringBootApplication
@Import({DynamoDBConfig.class}) // Inclui a configuração do DynamoDB que fizemos
@OpenAPIDefinition(info = @Info(
    title = "SAM - API de Usuários",
    version = "1.0",
    description = "API para gerenciamento de usuários do Sistema de Monitoramento de Ambientes",
    license = @License(name = "Apache 2.0", url = "https://www.apache.org/licenses/LICENSE-2.0"),
    contact = @Contact(name = "Caio Campolino (Dev)", email = "seu_email@dominio.com"), // Coloque seu email
    termsOfService = "http://meusite.com/termos_uso_api" // Exemplo
))
public class Application {

    private static final Logger log = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {
        log.info("Inicializando SAM - Serviço de Usuários...");
        // Define o "context path" da aplicação (ex: /sam-api/usuarios)
        System.setProperty("server.servlet.context-path", "/sam-api");
        new SpringApplicationBuilder(Application.class)
            .web(WebApplicationType.SERVLET) // Garante que é uma aplicação web
            .run(args);
        log.info("SAM - Serviço de Usuários inicializado com sucesso!");
    }
}