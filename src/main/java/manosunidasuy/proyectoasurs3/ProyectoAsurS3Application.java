package manosunidasuy.proyectoasurs3;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
		info = @Info(
				title = "ASUR",
				version = "1.0",
				description = "Documentación de las APIs del aplicativo de ASUR",
				contact = @Contact(name = "Manos Unidas UY", email = "tucorreo@ejemplo.com")
		)
)

@SpringBootApplication
public class ProyectoAsurS3Application {

	public static void main(String[] args) {
		SpringApplication.run(ProyectoAsurS3Application.class, args);
	}

}
