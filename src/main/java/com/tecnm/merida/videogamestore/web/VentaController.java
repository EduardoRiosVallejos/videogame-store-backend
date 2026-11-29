package com.tecnm.merida.videogamestore.web;

import com.tecnm.merida.videogamestore.dto.VentaRequest;
import com.tecnm.merida.videogamestore.dto.VentaResponse;
import com.tecnm.merida.videogamestore.service.VentaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VentaResponse registrar(
            @Valid @RequestBody VentaRequest request) {
        return ventaService.registrar(request);
    }

    @GetMapping
    public List<VentaResponse> obtenerTodas() {
        return ventaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public VentaResponse obtenerPorId(@PathVariable Long id) {
        return ventaService.obtenerPorId(id);
    }
}