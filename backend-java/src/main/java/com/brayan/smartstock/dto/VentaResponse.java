package com.brayan.smartstock.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaResponse {
    private Long id;
    private LocalDateTime fechaVenta;
    private BigDecimal total;
    private String estado;
    private String observacion;
}
