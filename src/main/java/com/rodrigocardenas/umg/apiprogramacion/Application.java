package com.rodrigocardenas.umg.apiprogramacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.rodrigocardenas.umg.apiprogramacion.client.ProductApiClient;

@SpringBootApplication
@EnableScheduling
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Bean
	public CommandLineRunner demoRunner(ProductApiClient client) {
		return args -> {
			System.out.println("[APP] Iniciando demo de cliente HTTP de productos...");
			// Espera breve para levantar servidor
			try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
			client.demoCalls();
		};
	}
}
