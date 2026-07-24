package com.josephantony.finledger;

import org.springframework.boot.SpringApplication;

public class TestFinledgerApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(FinledgerApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
