package com.example.demo.security;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                /*.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/home", "/login", "/registro", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/productos/**").hasAnyRole("ADMIN", "USER")
                        .requestMatchers("/ventas/**").hasAnyRole("ADMIN")
                        .requestMatchers("/api/reportes/ventas/**").hasAnyRole("ADMIN", "USER")
                        .anyRequest().authenticated()
                )*/
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/home", "/login", "/registro", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/productos/**").permitAll()
                        .requestMatchers("/ventas/**").permitAll()
                        .requestMatchers("/api/reportes/ventas/**").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/productos", true) // Redirige a productos después de login
                        .failureUrl("/login?error=true") // Parámetro para mostrar errores
                        //.failureHandler(authenticationFailureHandler()) // Manejador personalizado de errores
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout=true") // Parámetro para mensaje de logout
                        .permitAll()
                );
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(UsuarioRepository usuarioRepository, PasswordEncoder encoder) {
        return username -> {
            Usuario usuario = usuarioRepository.findByUsername(username)
                    .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

            // Depuración extendida
            System.out.println("\n=== DEBUG - INICIO DE AUTENTICACIÓN ===");
            System.out.println("Usuario solicitado: " + username);
            System.out.println("Usuario encontrado: " + usuario.getUsername());
            System.out.println("Rol del usuario: " + usuario.getRol());
            System.out.println("Contraseña almacenada (hash): " + usuario.getPassword());
            System.out.println("Longitud del hash: " + usuario.getPassword().length());
            System.out.println("¿Formato BCrypt válido? " + usuario.getPassword().startsWith("$2a$"));

            return User.builder()
                    .username(usuario.getUsername())
                    .password(usuario.getPassword())
                    .roles(usuario.getRol())
                    .build();
        };
    }
}