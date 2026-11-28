
package com.tecnm.merida.videogamestore.web;

import com.tecnm.merida.videogamestore.dto.ConsolaRequest;
import com.tecnm.merida.videogamestore.persistence.entity.Consola;
import com.tecnm.merida.videogamestore.service.ConsolaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consolas")
public class ConsolaController {

    private final ConsolaService consolaService;

    public ConsolaController(ConsolaService consolaService) {
        this.consolaService = consolaService;
    }

    @GetMapping
    public List<Consola> obtenerTodas() {
        return consolaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public Consola obtenerPorId(@PathVariable Long id) {
        return consolaService.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Consola guardar(@Valid @RequestBody ConsolaRequest request) {
        return consolaService.guardar(request);
    }

    @PutMapping("/{id}")
    public Consola actualizar(
            @PathVariable Long id,
            @Valid @RequestBody ConsolaRequest request) {
        return consolaService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        consolaService.eliminar(id);
    }
}
