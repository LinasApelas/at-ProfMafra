package com.mafra.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class DemoApplication {

	@PostMapping("/contato")
	public String criarcontato() {
		return "Contato criado com sucesso!";
	}

	@GetMapping("/listacontato")
	public String listacontato() {
		return "Lista de contatos";
	}

	@PutMapping("/atualizarcontato")
	public String atualizarcontato() {
		return "Contato atualizado com sucesso!";
	}

	@DeleteMapping("/deletarcontato")
	public String deletarcontato() {
		return "Contato deletado com sucesso!";
	}

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
