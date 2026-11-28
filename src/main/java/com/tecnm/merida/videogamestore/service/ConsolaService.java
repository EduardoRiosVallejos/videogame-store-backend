
package com.tecnm.merida.videogamestore.service;

import com.tecnm.merida.videogamestore.dto.ConsolaRequest;
import com.tecnm.merida.videogamestore.persistence.entity.Consola;
import com.tecnm.merida.videogamestore.persistence.repository.ConsolaRepository;
import org.springframework.stereotype.Service;
import com.tecnm.merida.videogamestore.service.RecursoNoEncontradoException;

import java.util.List;

@Service
public class ConsolaService {

    private final ConsolaRepository consolaRepository;

    public ConsolaService(ConsolaRepository consolaRepository) {
        this.consolaRepository = consolaRepository;
    }

    public List<Consola> obtenerTodas() {
        return consolaRepository.findAll();
    }

    public Consola obtenerPorId(Long id) {
        return consolaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Consola no encontrada"));
    }

    public Consola guardar(ConsolaRequest request) {
        Consola consola = new Consola();
        actualizarDatos(consola, request);
        return consolaRepository.save(consola);
    }

    public Consola actualizar(Long id, ConsolaRequest request) {
        Consola consola = obtenerPorId(id);
        actualizarDatos(consola, request);
        return consolaRepository.save(consola);
    }

    public void eliminar(Long id) {
        Consola consola = obtenerPorId(id);
        consolaRepository.delete(consola);
    }

    private void actualizarDatos(Consola consola, ConsolaRequest request) {
        consola.setNombre(request.getNombre());
        consola.setFabricante(request.getFabricante());
        consola.setGeneracion(request.getGeneracion());
        consola.setFechaLanzamiento(request.getFechaLanzamiento());
        consola.setDescripcion(request.getDescripcion());
    }
}
