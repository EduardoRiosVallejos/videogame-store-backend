package com.tecnm.merida.videogamestore.service;

import com.tecnm.merida.videogamestore.dto.ClienteRequest;
import com.tecnm.merida.videogamestore.dto.ClienteResponse;
import com.tecnm.merida.videogamestore.persistence.entity.Cliente;
import com.tecnm.merida.videogamestore.persistence.repository.ClienteRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    public ClienteService(
            ClienteRepository clienteRepository,
            PasswordEncoder passwordEncoder) {
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<ClienteResponse> obtenerTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    public ClienteResponse obtenerPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Cliente no encontrado"));

        return convertirAResponse(cliente);
    }

    public ClienteResponse guardar(ClienteRequest request) {

        if (clienteRepository.existsByCorreo(request.getCorreo())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El correo ya está registrado"
            );
        }

        Cliente cliente = new Cliente();
        actualizarDatos(cliente, request);
        cliente.setEstado(true);

        return convertirAResponse(clienteRepository.save(cliente));
    }

    public ClienteResponse actualizar(Long id, ClienteRequest request) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Cliente no encontrado"));

        if (clienteRepository.existsByCorreoAndIdClienteNot(
                request.getCorreo(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El correo ya está registrado por otro cliente"
            );
        }

        actualizarDatos(cliente, request);

        return convertirAResponse(clienteRepository.save(cliente));
    }

    public void eliminar(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Cliente no encontrado"));

        clienteRepository.delete(cliente);
    }

    private void actualizarDatos(Cliente cliente, ClienteRequest request) {
        cliente.setNombre(request.getNombre());
        cliente.setCorreo(request.getCorreo());
        cliente.setPassword(passwordEncoder.encode(request.getPassword()));
        cliente.setTelefono(request.getTelefono());
    }

    private ClienteResponse convertirAResponse(Cliente cliente) {
        ClienteResponse response = new ClienteResponse();

        response.setIdCliente(cliente.getIdCliente());
        response.setNombre(cliente.getNombre());
        response.setCorreo(cliente.getCorreo());
        response.setTelefono(cliente.getTelefono());
        response.setEstado(cliente.getEstado());

        return response;
    }
}