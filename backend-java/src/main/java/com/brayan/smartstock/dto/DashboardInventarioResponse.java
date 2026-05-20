package com.brayan.smartstock.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardInventarioResponse {
    private Long totalProductos;
    private Long productosNormales;
    private Long productosMedio;
    private Long productosAlto;
    private Long productosCriticos;
    private Integer cantidadTotalRecomendadaCompra;
    private BigDecimal valorTotalInventario;
    private String mensajeGeneral;
}
