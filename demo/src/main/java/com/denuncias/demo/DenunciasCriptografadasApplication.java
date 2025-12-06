package com.denuncias.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = {"com.denuncias.demo"})
@SpringBootApplication(exclude = {
		org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class
})
public class DenunciasCriptografadasApplication {

	public static void main(String[] args) {
		SpringApplication.run(DenunciasCriptografadasApplication.class, args);
	}
}
