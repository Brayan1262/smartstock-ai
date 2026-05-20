package com.brayan.smartstock.controller;

import com.brayan.smartstock.dto.AsistenteRequest;
import com.brayan.smartstock.dto.AsistenteResponse;
import com.brayan.smartstock.service.AsistenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/asistente")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AsistenteController {

    private final AsistenteService asistenteService;

    @PostMapping("/preguntar")
    public AsistenteResponse preguntar(@RequestBody AsistenteRequest request) {
        return asistenteService.responder(request.getPregunta());
    }
}
