package br.com.app_discolandia.acervo;

import org.springframework.boot.SpringApplication;

public class TestAcervoApplication {

	public static void main(String[] args) {
		SpringApplication.from(AcervoApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
