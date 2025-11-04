package br.com.senai.backend.primeiro_projeto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.senai.backend.primeiro_projeto.models.Exercicio3;

@SpringBootApplication
public class PrimeiroProjetoApplication {

	public static void main(String[] args) {
		SpringApplication.run(PrimeiroProjetoApplication.class, args);
		//Exercicio1 ex = new Exercicio1();
		//ex.mensagem();
		
		Exercicio3 ex3 = new Exercicio3();
		ex3.soma();

	}
}
