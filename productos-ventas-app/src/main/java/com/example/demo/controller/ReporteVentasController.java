package com.example.demo.controller;

import com.example.demo.dto.ReporteVentasDTO;
import com.example.demo.service.ReporteVentasService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
public class ReporteVentasController {

    private final ReporteVentasService reporteVentasService;

    @GetMapping("/ventas")
    public List<ReporteVentasDTO> generarReporteVentas(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        System.out.println(">>> Ejecutando generarReporte()");
        if (inicio != null && fin != null) {
            return reporteVentasService.generarReporteEntreFechas(inicio, fin);
        }
        return reporteVentasService.generarReporte();
    }
}