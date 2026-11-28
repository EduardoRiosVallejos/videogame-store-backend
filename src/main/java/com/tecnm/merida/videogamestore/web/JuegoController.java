
package com.tecnm.merida.videogamestore.web;

import com.tecnm.merida.videogamestore.dto.JuegoRequest;
import com.tecnm.merida.videogamestore.persistence.entity.Juego;
import com.tecnm.merida.videogamestore.service.JuegoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/juegos")
public class JuegoController {

    private final JuegoService juegoService;

    public JuegoController(JuegoService juegoService) {
        this.juegoService = juegoService;
    }

    @GetMapping
    public List<Juego> obtenerTodos() {
        return juegoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Juego obtenerPorId(@PathVariable Long id) {
        return juegoService.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Juego guardar(@Valid @RequestBody JuegoRequest request) {
        return juegoService.guardar(request);
    }

    @PutMapping("/{id}")
    public Juego actualizar(
            @PathVariable Long id,
            @Valid @RequestBody JuegoRequest request) {
        return juegoService.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        juegoService.eliminar(id);
    }
}
