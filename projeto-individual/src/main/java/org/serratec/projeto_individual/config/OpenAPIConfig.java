package org.serratec.projeto_individual.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class OpenAPIConfig {

		@Bean
		public OpenAPI myOpenApi() {
			Server devServer = new Server();
			devServer.setUrl("http://localhost:8080");
			devServer.setDescription("Api de teste");
			
			Contact contato = new Contact();
			contato.setEmail("canaldomassambani@gmail.com");
			contato.setName(null);
			contato.setUrl("www.linkedin.com/in/joão-pedro-breves-massambani-de-souza-246980264");
		
			License apacheLicense = new License().name("Apache License Version 2.0")
					.url("https://www.apache.org/licenses/LICENSE-2.0");
			
			Info info = new Info()
					.title("API - Controle de Manutenção de Veículos")
					.version("1.0")
					.contact(contato)
					.description("API desenvolvida para ter o controle de manutenções de veículos.")
					.termsOfService("https://www.serratec.org.br/")
					.license(apacheLicense);
			
			return new OpenAPI().info(info).servers(List.of(devServer));
		
	}
}