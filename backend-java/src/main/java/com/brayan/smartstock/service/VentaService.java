package com.brayan.smartstock.service;

import com.brayan.smartstock.dto.DetalleVentaRequest;
import com.brayan.smartstock.dto.VentaRequest;
import com.brayan.smartstock.dto.VentaResponse;
import com.brayan.smartstock.entity.DetalleVenta;
import com.brayan.smartstock.entity.MovimientoInventario;
import com.brayan.smartstock.entity.Producto;
import com.brayan.smartstock.entity.Venta;
import com.brayan.smartstock.repository.MovimientoInventarioRepository;
import com.brayan.smartstock.repository.ProductoRepository;
import com.brayan.smartstock.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final MovimientoInventarioRepository movimientoRepository;

    @Transactional
    public VentaResponse registrarVenta(VentaRequest request) {
        if (request.getDetalles() == null || request.getDetalles().isEmpty()) {
            throw new RuntimeException("La venta debe contener al menos un detalle");
        }

        Venta venta = new Venta();
        venta.setObservacion(request.getObservacion());
        venta.setDetalles(new ArrayList<>());
        venta.setTotal(BigDecimal.ZERO);

        BigDecimal total = BigDecimal.ZERO;

        for (DetalleVentaRequest dReq : request.getDetalles()) {
            Producto producto = productoRepository.findById(dReq.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto con id " + dReq.getProductoId() + " no encontrado"));

            if (producto.getEstado() == null || !producto.getEstado()) {
                throw new RuntimeException("El producto con id " + producto.getId() + " no está activo");
            }

            if (producto.getStockActual() == null || producto.getStockActual() < dReq.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el producto id " + producto.getId());
            }

            BigDecimal precioUnitario = producto.getPrecioVenta();
            BigDecimal subtotal = precioUnitario.multiply(BigDecimal.valueOf(dReq.getCantidad()));

            DetalleVenta detalle = DetalleVenta.builder()
                    .venta(venta)
                    .producto(producto)
                    .cantidad(dReq.getCantidad())
                    .precioUnitario(precioUnitario)
                    .subtotal(subtotal)
                    .build();

            venta.getDetalles().add(detalle);

            total = total.add(subtotal);

            int stockAnterior = producto.getStockActual();
            int stockNuevo = stockAnterior - dReq.getCantidad();
            producto.setStockActual(stockNuevo);
            productoRepository.save(producto);

            MovimientoInventario movimiento = MovimientoInventario.builder()
                    .producto(producto)
                    .tipoMovimiento("SALIDA")
                    .cantidad(dReq.getCantidad())
                    .stockAnterior(stockAnterior)
                    .stockNuevo(stockNuevo)
                    .motivo("Venta")
                    .build();
            movimientoRepository.save(movimiento);
        }

        venta.setTotal(total);

        Venta guardada = ventaRepository.save(venta);

        return VentaResponse.builder()
                .id(guardada.getId())
                .fechaVenta(guardada.getFechaVenta())
                .total(guardada.getTotal())
                .estado(guardada.getEstado())
                .observacion(guardada.getObservacion())
                .build();
    }

    public List<VentaResponse> listar() {
        List<Venta> ventas = ventaRepository.findAll();
        List<VentaResponse> resp = new ArrayList<>();
        for (Venta v : ventas) {
            resp.add(VentaResponse.builder()
                    .id(v.getId())
                    .fechaVenta(v.getFechaVenta())
                    .total(v.getTotal())
                    .estado(v.getEstado())
                    .observacion(v.getObservacion())
                    .build());
        }
        return resp;
    }

    public VentaResponse buscarPorId(Long id) {
        Venta v = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta con id " + id + " no encontrada"));
        return VentaResponse.builder()
                .id(v.getId())
                .fechaVenta(v.getFechaVenta())
                .total(v.getTotal())
                .estado(v.getEstado())
                .observacion(v.getObservacion())
                .build();
    }
}
