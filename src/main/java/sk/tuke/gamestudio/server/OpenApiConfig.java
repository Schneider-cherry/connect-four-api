package sk.tuke.gamestudio.server;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
//http://localhost:8080/swagger-ui.html
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("GameStudio REST API")
                        .version("1.0")
                        .description("REST-GameStudio"));
    }
}
