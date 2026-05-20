package com.brayan.smartstock.service;

import com.brayan.smartstock.dto.DashboardInventarioResponse;
import com.brayan.smartstock.dto.RecomendacionStockResponse;
import com.brayan.smartstock.entity.Producto;
import com.brayan.smartstock.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InteligenciaInventarioService {

    private final ProductoRepository productoRepository;

    public List<RecomendacionStockResponse> generarRecomendacionesStock() {
        List<Producto> productos = productoRepository.findByEstadoTrue();
        List<RecomendacionStockResponse> recomendaciones = new ArrayList<>();

        for (Producto producto : productos) {
            Integer stockActual = producto.getStockActual() != null ? producto.getStockActual() : 0;
            Integer stockMinimo = producto.getStockMinimo() != null ? producto.getStockMinimo() : 0;
            String nivelRiesgo;
            String mensaje;
            Integer cantidadRecomendadaCompra;

            if (stockActual <= 0) {
                nivelRiesgo = "CRITICO";
                mensaje = "Producto agotado. Se recomienda reposición inmediata.";
                cantidadRecomendadaCompra = stockMinimo * 3;
            } else if (stockActual <= stockMinimo) {
                nivelRiesgo = "ALTO";
                mensaje = "Stock por debajo o igual al mínimo. Reponer pronto.";
                cantidadRecomendadaCompra = (stockMinimo * 3) - stockActual;
            } else if (stockActual <= stockMinimo * 2) {
                nivelRiesgo = "MEDIO";
                mensaje = "Stock moderado. Se recomienda monitorear el producto.";
                cantidadRecomendadaCompra = Math.max((stockMinimo * 2) - stockActual, 0);
            } else {
                nivelRiesgo = "NORMAL";
                mensaje = "Stock suficiente.";
                cantidadRecomendadaCompra = 0;
            }

            recomendaciones.add(RecomendacionStockResponse.builder()
                    .productoId(producto.getId())
                    .nombreProducto(producto.getNombre())
                    .sku(producto.getSku())
                    .stockActual(stockActual)
                    .stockMinimo(stockMinimo)
                    .nivelRiesgo(nivelRiesgo)
                    .mensaje(mensaje)
                    .cantidadRecomendadaCompra(cantidadRecomendadaCompra)
                    .build());
        }

        return recomendaciones;
    }

    public DashboardInventarioResponse generarDashboardInventario() {
        List<RecomendacionStockResponse> recomendaciones = generarRecomendacionesStock();
        long productosCriticos = 0;
        long productosAlto = 0;
        long productosMedio = 0;
        long productosNormales = 0;
        int cantidadTotalRecomendadaCompra = 0;
        BigDecimal valorTotalInventario = BigDecimal.ZERO;

        for (RecomendacionStockResponse recomendacion : recomendaciones) {
            switch (recomendacion.getNivelRiesgo()) {
                case "CRITICO" -> productosCriticos++;
                case "ALTO" -> productosAlto++;
                case "MEDIO" -> productosMedio++;
                case "NORMAL" -> productosNormales++;
                default -> {}
            }
            cantidadTotalRecomendadaCompra += recomendacion.getCantidadRecomendadaCompra() != null ? recomendacion.getCantidadRecomendadaCompra() : 0;
        }

        List<Producto> productos = productoRepository.findByEstadoTrue();
        for (Producto producto : productos) {
            Integer stockActual = producto.getStockActual() != null ? producto.getStockActual() : 0;
            BigDecimal precioVenta = producto.getPrecioVenta() != null ? producto.getPrecioVenta() : BigDecimal.ZERO;
            valorTotalInventario = valorTotalInventario.add(precioVenta.multiply(BigDecimal.valueOf(stockActual)));
        }

        String mensajeGeneral;
        if (productosCriticos > 0) {
            mensajeGeneral = "Existen productos críticos que requieren reposición inmediata.";
        } else if (productosAlto > 0) {
            mensajeGeneral = "Existen productos con stock bajo que deben reponerse pronto.";
        } else if (productosMedio > 0) {
            mensajeGeneral = "Existen productos con stock moderado que deben monitorearse.";
        } else {
            mensajeGeneral = "El inventario se encuentra en buen estado.";
        }

        return DashboardInventarioResponse.builder()
                .totalProductos((long) productos.size())
                .productosNormales(productosNormales)
                .productosMedio(productosMedio)
                .productosAlto(productosAlto)
                .productosCriticos(productosCriticos)
                .cantidadTotalRecomendadaCompra(cantidadTotalRecomendadaCompra)
                .valorTotalInventario(valorTotalInventario)
                .mensajeGeneral(mensajeGeneral)
                .build();
    }
}
