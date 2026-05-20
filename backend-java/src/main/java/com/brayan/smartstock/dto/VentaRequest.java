package com.brayan.smartstock.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaRequest {
    private String observacion;
    private List<DetalleVentaRequest> detalles;
}
