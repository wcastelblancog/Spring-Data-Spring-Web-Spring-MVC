package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repository.VentaRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VentaService {
    private final VentaRepository ventaRepository;
    private final UsuarioService usuarioService;

    public VentaService(VentaRepository ventaRepository, UsuarioService usuarioService) {
        this.ventaRepository = ventaRepository;
        this.usuarioService = usuarioService;
    }

    public Venta crearVenta(List<DetalleVenta> detalles) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Usuario usuario = usuarioService.findByUsername(username);

        Venta venta = new Venta();
        venta.setUsuario(usuario);
        venta.setFecha(LocalDateTime.now());

        detalles.forEach(detalle -> {
            detalle.setVenta(venta);
            detalle.setSubtotal(detalle.getPrecioUnitario() * detalle.getCantidad());
        });

        venta.setDetalles(detalles);
        return ventaRepository.save(venta);
    }

    public List<Venta> obtenerTodas() {
        return ventaRepository.findAll();
    }
}