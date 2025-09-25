package com.example.ac1;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.ac1.models.diretor;
import com.example.ac1.models.filmes;
import com.example.ac1.repositories.DiretorRepository;
import com.example.ac1.repositories.FilmeRepository;

@SpringBootApplication
public class Ac1Application {

	@Bean
	CommandLineRunner init(
			@Autowired FilmeRepository FilmeRepository,
			@Autowired DiretorRepository DiretorRepository) {
		return args -> {
			diretor d1 = new diretor(null, null, "Peter Jackson");
			diretor d2 = new diretor(null, null, "Kathryn Bigelow");

			DiretorRepository.save(d1);
			DiretorRepository.save(d2);

			FilmeRepository.save(
					new filmes(null, d1, "O Senhor dos Aneis: A Sociedade do Anel", 300));
			FilmeRepository.save(
					new filmes(null, d1, "O Hobbit: A Desolação de Smaug", 300));
			FilmeRepository.save(
					new filmes(null, d1, "O Senhor dos Aneis: O Retorno do Rei", 400));
			FilmeRepository.save(
					new filmes(null, d2, "Guerra ao Terror", 240));

			System.out.println("Filmes que começam com 'O Senhor'");
			FilmeRepository.findByTituloStartingWith("O Senhor").forEach(System.out::println);

			System.out.println("Diretores e respectivos filmes: ");
			Optional<diretor> dir = DiretorRepository.findById(2L);
			if (dir.isPresent()) {
				System.out.println(dir.get().getNome());
				for (filmes filme : dir.get().filmes)
					System.out.println(filme.getTitulo());
			}
		};

	};

	public static void main(String[] args) {
		SpringApplication.run(Ac1Application.class, args);
	}
}
