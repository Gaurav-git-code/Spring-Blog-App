package com.darknightcoder.blogging;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info = @Info(
                title = "Spring Boot Blog App REST APIs",
                description = "Spring Boot Blog App REST API documentation",
                version = "V1.0",
                contact = @Contact(
                        name = "Gaurav Suman",
                        email = "darknightcoder@gmail.com",
                        url ="www.github.com"
                ),
                license = @License(
                        name = "LICENCE DARK NIGHT CODER CORP",
                        url = "www.github.com"
                )
        )
)
public class BloggingApplication {

    public static void main(String[] args) {
        SpringApplication.run(BloggingApplication.class, args);
    }

}
