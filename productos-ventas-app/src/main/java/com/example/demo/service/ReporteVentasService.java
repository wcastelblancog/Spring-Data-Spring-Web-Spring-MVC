package com.example.demo.service;

import com.example.demo.dto.ReporteVentasDTO;
import com.example.demo.repository.ReporteVentasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReporteVentasService {

    private final ReporteVentasRepository reporteVentasRepository;

    public List<ReporteVentasDTO> generarReporte() {
        return reporteVentasRepository.findReporteVentas();
    }

    public List<ReporteVentasDTO> generarReporteEntreFechas(LocalDate inicio, LocalDate fin) {
        return reporteVentasRepository.findReporteVentasByFecha(inicio, fin);
    }
}