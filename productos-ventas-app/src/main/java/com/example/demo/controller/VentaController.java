package com.example.demo.controller;

import com.example.demo.model.DetalleVenta;
import com.example.demo.model.Producto;
import com.example.demo.model.Venta;
import com.example.demo.service.ProductoService;
import com.example.demo.service.VentaService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/ventas")
public class VentaController {
    private final VentaService ventaService;
    private final ProductoService productoService;
    private List<DetalleVenta> detallesTemporales = new ArrayList<>();

    public VentaController(VentaService ventaService, ProductoService productoService) {
        this.ventaService = ventaService;
        this.productoService = productoService;
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public String listarVentas(Model model) {
        model.addAttribute("ventas", ventaService.obtenerTodas());
        return "ventas/listar";
    }

    @GetMapping("/nueva")
    @PreAuthorize("isAuthenticated()")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("productos", productoService.obtenerTodos());
        model.addAttribute("detalles", detallesTemporales);
        return "ventas/formulario";
    }

    @PostMapping("/agregar")
    @PreAuthorize("isAuthenticated()")
    public String agregarDetalle(@RequestParam Long productoId, @RequestParam Integer cantidad) {
        Producto producto = productoService.obtenerPorId(productoId);

        DetalleVenta detalle = new DetalleVenta();
        detalle.setProducto(producto);
        detalle.setCantidad(cantidad);
        detalle.setPrecioUnitario(producto.getPrecio());

        detallesTemporales.add(detalle);
        return "redirect:/ventas/nueva";
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public String guardarVenta() {
        ventaService.crearVenta(detallesTemporales);
        detallesTemporales.clear();
        return "redirect:/ventas";
    }
}