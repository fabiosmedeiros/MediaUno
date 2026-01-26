package br.com.fabiocorp.mediauno;

import br.com.fabiocorp.mediauno.presentation.Principal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MediaunoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(MediaunoApplication.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("*************************************");
		System.out.println("***** Obtendo dados da API OMDB *****");
		System.out.println("*************************************");
		System.out.println();

		Principal principal = new Principal();

		principal.exibirMenu();
	}

}
