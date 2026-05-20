package com.brayan.smartstock.controller;

import com.brayan.smartstock.dto.DashboardInventarioResponse;
import com.brayan.smartstock.dto.RecomendacionStockResponse;
import com.brayan.smartstock.service.InteligenciaInventarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ia")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class InteligenciaInventarioController {

    private final InteligenciaInventarioService inteligenciaInventarioService;

    @GetMapping("/recomendaciones-stock")
    public ResponseEntity<List<RecomendacionStockResponse>> obtenerRecomendacionesStock() {
        return ResponseEntity.ok(inteligenciaInventarioService.generarRecomendacionesStock());
    }

    @GetMapping("/dashboard")
    public ResponseEntity<DashboardInventarioResponse> obtenerDashboardInventario() {
        return ResponseEntity.ok(inteligenciaInventarioService.generarDashboardInventario());
    }
}
