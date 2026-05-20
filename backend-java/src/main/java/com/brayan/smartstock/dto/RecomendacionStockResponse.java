package com.brayan.smartstock.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RecomendacionStockResponse {

    private Long productoId;
    private String nombreProducto;
    private String sku;
    private Integer stockActual;
    private Integer stockMinimo;
    private String nivelRiesgo;
    private String mensaje;
    private Integer cantidadRecomendadaCompra;
}
