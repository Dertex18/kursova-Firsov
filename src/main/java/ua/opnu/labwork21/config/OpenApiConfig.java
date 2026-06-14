package main.java.ua.opnu.labwork21.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI coworkingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Система управління коворкінгом")
                        .version("1.0.0")
                        .description("""
                                REST API для системи бронювання робочих місць у коворкінгу.
                                
                                Система дозволяє:
                                - Управляти будівлями та робочими місцями (офіси, переговорні кімнати, відкриті зони)
                                - Реєструвати користувачів та зберігати їхні контактні дані
                                - Створювати, переглядати та скасовувати бронювання робочих місць
                                - Класифікувати робочі місця за типами (hot-desk, приватний офіс, конференц-зал тощо)
                                - Отримувати список активних бронювань та робочих місць у конкретній будівлі
                                
                                Технічний стек: Java 17, Spring Boot 3, Spring Data JPA, PostgreSQL, Hibernate Validator, Springdoc OpenAPI 3.
                                """)
                        .contact(new Contact()
                                .name("Кафедра комп'ютерних наук та інженерії програмного забезпечення, ОПНУ")
                                .email("cs@opnu.edu.ua")
                        )
                );
    }
}
