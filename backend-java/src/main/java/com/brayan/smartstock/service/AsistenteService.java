package com.brayan.smartstock.service;

import com.brayan.smartstock.dto.AsistenteResponse;
import com.brayan.smartstock.dto.RecomendacionStockResponse;
import com.brayan.smartstock.entity.DetalleVenta;
import com.brayan.smartstock.entity.Producto;
import com.brayan.smartstock.entity.Venta;
import com.brayan.smartstock.repository.DetalleVentaRepository;
import com.brayan.smartstock.repository.ProductoRepository;
import com.brayan.smartstock.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AsistenteService {

    private final ProductoRepository productoRepository;
    private final VentaRepository ventaRepository;
    private final DetalleVentaRepository detalleVentaRepository;
    private final InteligenciaInventarioService inteligenciaInventarioService;

    public AsistenteResponse responder(String pregunta) {
        String q = pregunta == null ? "" : pregunta.toLowerCase();

        long totalProductos = productoRepository.count();
        long totalVentas = ventaRepository.count();

        List<Venta> ventas = ventaRepository.findAll();
        List<DetalleVenta> detalles = detalleVentaRepository.findAll();

        BigDecimal totalVendido = ventas.stream()
                .map(v -> v.getTotal() != null ? v.getTotal() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal promedioVenta = totalVentas > 0
                ? totalVendido.divide(BigDecimal.valueOf(totalVentas), 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        BigDecimal totalGanancias = detalles.stream()
                .filter(d -> d.getProducto() != null)
                .map(d -> {
                    BigDecimal precioVenta = d.getPrecioUnitario() != null ? d.getPrecioUnitario() : BigDecimal.ZERO;
                    BigDecimal costo = d.getProducto().getPrecioCompra() != null ? d.getProducto().getPrecioCompra() : BigDecimal.ZERO;
                    BigDecimal cantidad = BigDecimal.valueOf(d.getCantidad() != null ? d.getCantidad() : 0);
                    return precioVenta.subtract(costo).multiply(cantidad);
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal valorTotalInventario = inteligenciaInventarioService.generarDashboardInventario().getValorTotalInventario();
        List<RecomendacionStockResponse> recomendaciones = inteligenciaInventarioService.generarRecomendacionesStock();

        List<String> criticos = recomendaciones.stream()
                .filter(r -> "CRITICO".equalsIgnoreCase(r.getNivelRiesgo()))
                .map(RecomendacionStockResponse::getNombreProducto)
                .collect(Collectors.toList());

        List<String> bajoStock = recomendaciones.stream()
                .filter(r -> "CRITICO".equalsIgnoreCase(r.getNivelRiesgo()) || "ALTO".equalsIgnoreCase(r.getNivelRiesgo()) || "MEDIO".equalsIgnoreCase(r.getNivelRiesgo()))
                .map(RecomendacionStockResponse::getNombreProducto)
                .collect(Collectors.toList());

        List<Producto> productos = productoRepository.findByEstadoTrue();

        Map<String, Integer> ventasPorProducto = detalles.stream()
                .filter(d -> d.getProducto() != null && d.getCantidad() != null)
                .collect(Collectors.groupingBy(d -> d.getProducto().getNombre(), Collectors.summingInt(DetalleVenta::getCantidad)));

        List<String> topVendidos = ventasPorProducto.entrySet().stream()
                .sorted(Comparator.comparingInt(Map.Entry<String, Integer>::getValue).reversed())
                .limit(3)
                .map(entry -> entry.getKey() + " (" + entry.getValue() + " vend.)")
                .collect(Collectors.toList());

        List<String> topInventario = productos.stream()
                .sorted(Comparator.comparingInt((Producto p) -> p.getStockActual() != null ? p.getStockActual() : 0).reversed())
                .limit(3)
                .map(p -> p.getNombre() + " (" + (p.getStockActual() != null ? p.getStockActual() : 0) + " uds)")
                .collect(Collectors.toList());

        String resumenGeneral = buildResumenGeneral(totalProductos, totalVentas, totalVendido, promedioVenta, totalGanancias, valorTotalInventario, criticos, bajoStock, topVendidos, topInventario);

        if (q.contains("cuántos") && q.contains("productos")) {
            return new AsistenteResponse("Actualmente tienes " + totalProductos + " productos activos en el catálogo.");
        }

        if (q.contains("cuánto vale") || q.contains("valor del inventario") || q.contains("valor inventario") || q.contains("inventario")) {
            return new AsistenteResponse("El valor actual del inventario es: S/ " + valorTotalInventario.toPlainString() + ".");
        }

        if (q.contains("crític") || q.contains("critico") || q.contains("crítico")) {
            if (criticos.isEmpty()) {
                return new AsistenteResponse("No hay productos críticos en este momento. El inventario está estable.");
            }
            return new AsistenteResponse("Productos críticos: " + String.join(", ", criticos.stream().limit(6).collect(Collectors.toList())) + ". Debes reponerlos inmediatamente.");
        }

        if (q.contains("reponer") || q.contains("reposición") || q.contains("comprar")) {
            if (bajoStock.isEmpty()) {
                return new AsistenteResponse("No hay productos urgentes para reponer. El stock es saludable por ahora.");
            }
            return new AsistenteResponse("Productos a reponer: " + String.join(", ", bajoStock.stream().limit(8).collect(Collectors.toList())) + ". Revisa las cantidades recomendadas en el panel de recomendaciones.");
        }

        if (q.contains("ventas") || q.contains("vendido") || q.contains("facturación") || q.contains("ingresos") || q.contains("facturar")) {
            String top;
            if (!topVendidos.isEmpty()) {
                top = "Los productos más vendidos son " + String.join(", ", topVendidos) + ".";
            } else if (!topInventario.isEmpty()) {
                top = "No hay suficientes datos de ventas; los productos con más stock actualmente son " + String.join(", ", topInventario) + ".";
            } else {
                top = "Aún no hay datos de ventas disponibles.";
            }
            return new AsistenteResponse("Se han registrado " + totalVentas + " ventas. Total vendido: S/ " + totalVendido.toPlainString() + ". Promedio por venta: S/ " + promedioVenta.toPlainString() + ". " + top);
        }

        if (q.contains("ganancia") || q.contains("beneficio") || q.contains("margen")) {
            if (totalGanancias.compareTo(BigDecimal.ZERO) == 0) {
                return new AsistenteResponse("Todavía no hay suficientes datos para calcular ganancias reales. Revisa tus ventas y detalles de costo.");
            }
            return new AsistenteResponse("Ganancia estimada actual: S/ " + totalGanancias.toPlainString() + ".");
        }

        if (q.contains("cómo va") || q.contains("cómo está") || q.contains("estado") || q.contains("resumen") || q.contains("qué tal") || q.contains("cuál es la situación")) {
            return new AsistenteResponse(resumenGeneral);
        }

        if ((q.contains("mejor") || q.contains("top")) && q.contains("producto")) {
            if (!topVendidos.isEmpty()) {
                return new AsistenteResponse("Los productos con mejor rotación son " + String.join(", ", topVendidos) + ".");
            }
            return new AsistenteResponse("Aún no hay ventas suficientes para identificar los productos con mejor rotación.");
        }

        if (q.contains("ultimo") || q.contains("última") || q.contains("reciente")) {
            if (ventas.isEmpty()) {
                return new AsistenteResponse("Aún no se han registrado ventas recientes.");
            }
            String ultimas = ventas.stream()
                    .sorted(Comparator.comparing(Venta::getFechaVenta).reversed())
                    .limit(3)
                    .map(v -> "Venta " + v.getId() + " por S/ " + (v.getTotal() != null ? v.getTotal().toPlainString() : "0") + " en " + v.getFechaVenta())
                    .collect(Collectors.joining("; "));
            return new AsistenteResponse("Últimas ventas: " + ultimas + ".");
        }

        return new AsistenteResponse(resumenGeneral + " Pregunta lo que quieras sobre tu inventario, ventas o stock y te responderé con datos reales del negocio.");
    }

    private String buildResumenGeneral(long totalProductos, long totalVentas, BigDecimal totalVendido, BigDecimal promedioVenta, BigDecimal totalGanancias, BigDecimal valorInventario,
                                       List<String> criticos, List<String> bajoStock, List<String> topVendidos, List<String> topInventario) {
        StringBuilder sb = new StringBuilder();
        sb.append("Resumen actual: ");
        sb.append(totalProductos).append(" productos activos, ");
        sb.append(totalVentas).append(" ventas registradas y S/ ").append(totalVendido.toPlainString()).append(" vendidos. ");
        sb.append("Valor del inventario: S/ ").append(valorInventario.toPlainString()).append(". ");
        if (totalVentas > 0) {
            sb.append("Promedio de venta: S/ ").append(promedioVenta.toPlainString()).append(". ");
        }
        if (totalGanancias.compareTo(BigDecimal.ZERO) != 0) {
            sb.append("Ganancia estimada: S/ ").append(totalGanancias.toPlainString()).append(". ");
        }

        if (!criticos.isEmpty()) {
            sb.append("Productos críticos: ").append(String.join(", ", criticos.stream().limit(5).collect(Collectors.toList()))).append(". ");
        } else if (!bajoStock.isEmpty()) {
            sb.append("Productos con stock bajo: ").append(String.join(", ", bajoStock.stream().limit(5).collect(Collectors.toList()))).append(". ");
        } else {
            sb.append("El inventario está en buen estado y sin alertas críticas. ");
        }

        if (!topVendidos.isEmpty()) {
            sb.append("Productos top de ventas: ").append(String.join(", ", topVendidos)).append(".");
        } else if (!topInventario.isEmpty()) {
            sb.append("Los productos con mayor inventario son: ").append(String.join(", ", topInventario)).append(".");
        }

        return sb.toString();
    }
}
