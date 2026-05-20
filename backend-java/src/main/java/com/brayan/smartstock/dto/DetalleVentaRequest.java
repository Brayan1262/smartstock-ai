package com.brayan.smartstock.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleVentaRequest {
    private Long productoId;
    private Integer cantidad;
}
