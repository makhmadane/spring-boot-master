package sn.master1.springboot.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Documentation Master 1 KM")
                        .version("1.0")
                        .description("Documentation de mon API REST")
                        .contact(new Contact()
                                .name("Makhmadane LO")
                                .email("email@example.com")));
    }
}