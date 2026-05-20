package com.brayan.smartstock.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "productos", uniqueConstraints = @UniqueConstraint(columnNames = "sku"))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message = "El nombre del producto es obligatorio")
    private String nombre;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "El SKU es obligatorio")
    private String sku;

    private String descripcion;

    @Column(nullable = false)
    @NotNull(message = "El precio de compra es obligatorio")
    private BigDecimal precioCompra;

    @Column(nullable = false)
    @NotNull(message = "El precio de venta es obligatorio")
    private BigDecimal precioVenta;

    @Column(nullable = false)
    @NotNull(message = "El stock actual es obligatorio")
    private Integer stockActual;

    @Column(nullable = false)
    @NotNull(message = "El stock mínimo es obligatorio")
    private Integer stockMinimo;

    private Boolean estado;

    private LocalDateTime fechaRegistro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Categoria categoria;

    @PrePersist
    public void prePersist() {
        if (estado == null) {
            estado = true;
        }
        if (fechaRegistro == null) {
            fechaRegistro = LocalDateTime.now();
        }
    }
}
