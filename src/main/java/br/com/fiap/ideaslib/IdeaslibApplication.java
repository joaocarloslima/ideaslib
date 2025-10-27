package br.com.fiap.ideaslib;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class IdeaslibApplication {

	public static void main(String[] args) {
		SpringApplication.run(IdeaslibApplication.class, args);
	}

}
