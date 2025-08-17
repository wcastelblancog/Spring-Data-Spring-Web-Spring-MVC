package com.example.demo.repository;

import com.example.demo.dto.ReporteVentasDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ReporteVentasRepository {

    private final JdbcTemplate jdbcTemplate;

    public List<ReporteVentasDTO> findReporteVentas() {
        String sql = """
            SELECT 
                DATE(v.fecha) as fecha, 
                u.username, 
                p.nombre as nombreProducto, 
                dv.cantidad, 
                dv.precio_unitario as precioUnitario, 
                dv.subtotal
            FROM detalle_ventas dv
            INNER JOIN ventas v ON v.id = dv.venta_id
            INNER JOIN productos p ON p.id = dv.producto_id
            INNER JOIN usuarios u ON u.id = v.usuario_id
            """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new ReporteVentasDTO(
                        rs.getDate("fecha").toLocalDate(),
                        rs.getString("username"),
                        rs.getString("nombreProducto"),
                        rs.getInt("cantidad"),
                        rs.getBigDecimal("precioUnitario"),
                        rs.getBigDecimal("subtotal")
                ));
    }

    public List<ReporteVentasDTO> findReporteVentasByFecha(LocalDate inicio, LocalDate fin) {
        String sql = """
            SELECT 
                DATE(v.fecha) as fecha, 
                u.username, 
                p.nombre as nombreProducto, 
                dv.cantidad, 
                dv.precio_unitario as precioUnitario, 
                dv.subtotal
            FROM detalle_ventas dv
            INNER JOIN ventas v ON v.id = dv.venta_id
            INNER JOIN productos p ON p.id = dv.producto_id
            INNER JOIN usuarios u ON u.id = v.usuario_id
            WHERE DATE(v.fecha) BETWEEN ? AND ?
            """;

        return jdbcTemplate.query(sql,
                new Object[]{inicio, fin},
                (rs, rowNum) -> new ReporteVentasDTO(
                        rs.getDate("fecha").toLocalDate(),
                        rs.getString("username"),
                        rs.getString("nombreProducto"),
                        rs.getInt("cantidad"),
                        rs.getBigDecimal("precioUnitario"),
                        rs.getBigDecimal("subtotal")
                ));
    }
}