import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskApi() {
        return new OpenAPI()
            .info(new Info()
                .title("Task / Ticket Service API")
                .description("tasks, sla tracking, audit trail")
                .version("v1"))
            .externalDocs(new ExternalDocumentation()
                .description("openapi auto via springdoc")
            );
    }
}
