package net.microservices.orderservice;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
		info = @Info(
				title = "Order Service REST APIs",
				description = "Order Service REST APIs Documentation",
				version = "v1.0",
				contact = @Contact(
						name = "Pavel",
						email = "pavel@gmail.com",
						url = "https://www.pavel.net"
				),
				license = @License(
						name = "Apache 2.0",
						url = "https://www.pavel.net/license"
				)
		),
		externalDocs = @ExternalDocumentation(
				description = "Order Service Doc",
				url = "https://www.pavel.net/docs"
		)
)
@SpringBootApplication
public class OrderServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderServiceApplication.class, args);
	}

}
