package com.example.demo.controller;

import com.example.demo.model.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    @GetMapping("/login")
    public String mostrarLogin(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "exception", required = false) String exception,
            @RequestParam(value = "logout", required = false) String logout,
            Model model) {

        if (error != null) {
            model.addAttribute("error", "Credenciales incorrectas");

            if (exception != null) {
                if (exception.contains("BadCredentialsException")) {
                    model.addAttribute("error", "Usuario o contraseña incorrectos");
                } else if (exception.contains("DisabledException")) {
                    model.addAttribute("error", "Cuenta deshabilitada");
                }
            }
        }

        if (logout != null) {
            model.addAttribute("mensaje", "Has cerrado sesión correctamente");
        }

        return "auth/login";
    }

    @GetMapping("/registro")
    public String mostrarRegistro(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "auth/registro";
    }

    @PostMapping("/registro")
    public String registrarUsuario(Usuario usuario) {
        usuario.setRol("USER");
        usuarioService.crearUsuario(usuario);
        return "redirect:/login";
    }
}