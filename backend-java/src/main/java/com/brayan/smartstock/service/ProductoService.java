package com.brayan.smartstock.service;

import com.brayan.smartstock.entity.Producto;
import com.brayan.smartstock.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto con id " + id + " no encontrado"));
    }

    public Producto crear(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) {
        Producto existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecioCompra(datos.getPrecioCompra());
        existente.setPrecioVenta(datos.getPrecioVenta());
        existente.setStockActual(datos.getStockActual());
        existente.setStockMinimo(datos.getStockMinimo());
        existente.setSku(datos.getSku());
        existente.setCategoria(datos.getCategoria());
        return productoRepository.save(existente);
    }

    public void desactivar(Long id) {
        Producto existente = buscarPorId(id);
        existente.setEstado(false);
        productoRepository.save(existente);
    }

    public List<Producto> listarProductosBajoStock() {
        return productoRepository.findProductosBajoStock();
    }
}
