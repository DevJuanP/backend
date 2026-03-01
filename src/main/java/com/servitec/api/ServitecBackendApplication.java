package com.servitec.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/servicios")
public class ServitecBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServitecBackendApplication.class, args);
	}
	
	@GetMapping("/hola")
    public String saludar() {
        return "Hola desde el Backend de Servitec! 🚀";
    }

}
