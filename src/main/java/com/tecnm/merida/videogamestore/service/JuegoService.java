
package com.tecnm.merida.videogamestore.service;

import com.tecnm.merida.videogamestore.dto.JuegoRequest;
import com.tecnm.merida.videogamestore.persistence.entity.Consola;
import com.tecnm.merida.videogamestore.persistence.entity.Juego;
import com.tecnm.merida.videogamestore.persistence.repository.ConsolaRepository;
import com.tecnm.merida.videogamestore.persistence.repository.JuegoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JuegoService {

    private final JuegoRepository juegoRepository;
    private final ConsolaRepository consolaRepository;

    public JuegoService(
            JuegoRepository juegoRepository,
            ConsolaRepository consolaRepository) {
        this.juegoRepository = juegoRepository;
        this.consolaRepository = consolaRepository;
    }

    public List<Juego> obtenerTodos() {
        return juegoRepository.findAll();
    }

    public Juego obtenerPorId(Long id) {
        return juegoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Juego no encontrado"));
    }

    public Juego guardar(JuegoRequest request) {
        Juego juego = new Juego();
        actualizarDatos(juego, request);
        return juegoRepository.save(juego);
    }

    public Juego actualizar(Long id, JuegoRequest request) {
        Juego juego = obtenerPorId(id);
        actualizarDatos(juego, request);
        return juegoRepository.save(juego);
    }

    public void eliminar(Long id) {
        Juego juego = obtenerPorId(id);
        juegoRepository.delete(juego);
    }

    private void actualizarDatos(Juego juego, JuegoRequest request) {
        Consola consola = consolaRepository.findById(request.getConsolaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Consola no encontrada"));

        juego.setNombre(request.getNombre());
        juego.setGenero(request.getGenero());
        juego.setClasificacion(request.getClasificacion());
        juego.setPrecio(request.getPrecio());
        juego.setStock(request.getStock());
        juego.setConsola(consola);
    }
}
