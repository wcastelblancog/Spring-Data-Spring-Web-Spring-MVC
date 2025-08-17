package com.example.demo;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class DemoApplication {
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner checkAuth(UsuarioRepository usuarioRepo, PasswordEncoder encoder) {
		return args -> {
			System.out.println("\n=== PRUEBA DE AUTENTICACIÓN ===");

			// 1. Buscar el usuario admin
			Usuario admin = usuarioRepo.findByUsername("admin")
					.orElseThrow(() -> new RuntimeException("Usuario admin no encontrado"));

			// 2. Verificar contraseña
			boolean matches = encoder.matches("password", admin.getPassword());
			System.out.println("¿Contraseña válida? " + matches);

			// 3. Mostrar detalles
			System.out.println("Usuario: " + admin.getUsername());
			System.out.println("Contraseña almacenada: " + admin.getPassword());
			System.out.println("Longitud: " + admin.getPassword().length());
		};
	}
}