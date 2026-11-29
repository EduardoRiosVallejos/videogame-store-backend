package com.tecnm.merida.videogamestore.service;

import com.tecnm.merida.videogamestore.dto.*;
import com.tecnm.merida.videogamestore.persistence.entity.*;
import com.tecnm.merida.videogamestore.persistence.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final ClienteRepository clienteRepository;
    private final JuegoRepository juegoRepository;

    public VentaService(
            VentaRepository ventaRepository,
            ClienteRepository clienteRepository,
            JuegoRepository juegoRepository) {
        this.ventaRepository = ventaRepository;
        this.clienteRepository = clienteRepository;
        this.juegoRepository = juegoRepository;
    }

    @Transactional
    public VentaResponse registrar(VentaRequest request) {

        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Cliente no encontrado"));

        if (!Boolean.TRUE.equals(cliente.getEstado())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El cliente está inactivo"
            );
        }

        Venta venta = new Venta();
        venta.setCliente(cliente);
        venta.setFechaVenta(LocalDateTime.now());
        venta.setMetodoPago(request.getMetodoPago());
        venta.setEstado("COMPLETADA");

        BigDecimal total = BigDecimal.ZERO;
        List<VentaDetalle> detalles = new ArrayList<>();

        for (VentaDetalleRequest detalleRequest : request.getDetalles()) {

            Juego juego = juegoRepository.findById(detalleRequest.getJuegoId())
                    .orElseThrow(() ->
                            new RecursoNoEncontradoException("Juego no encontrado"));

            Integer cantidad = detalleRequest.getCantidad();

            if (juego.getStock() < cantidad) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Stock insuficiente para el juego: " + juego.getNombre()
                );
            }

            BigDecimal precioUnitario = juego.getPrecio();

            BigDecimal subtotal = precioUnitario.multiply(
                    BigDecimal.valueOf(cantidad)
            );

            juego.setStock(juego.getStock() - cantidad);

            VentaDetalle detalle = new VentaDetalle();
            detalle.setVenta(venta);
            detalle.setJuego(juego);
            detalle.setCantidad(cantidad);
            detalle.setPrecioUnitario(precioUnitario);
            detalle.setSubtotal(subtotal);

            detalles.add(detalle);
            total = total.add(subtotal);
        }

        venta.setDetalles(detalles);
        venta.setTotal(total);

        Venta ventaGuardada = ventaRepository.save(venta);

        return convertirAResponse(ventaGuardada);
    }

    @Transactional(readOnly = true)
    public List<VentaResponse> obtenerTodas() {
        return ventaRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public VentaResponse obtenerPorId(Long id) {

        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Venta no encontrada"));

        return convertirAResponse(venta);
    }

    private VentaResponse convertirAResponse(Venta venta) {

        VentaResponse response = new VentaResponse();

        response.setIdVenta(venta.getIdVenta());
        response.setClienteId(venta.getCliente().getIdCliente());
        response.setNombreCliente(venta.getCliente().getNombre());
        response.setFechaVenta(venta.getFechaVenta());
        response.setTotal(venta.getTotal());
        response.setMetodoPago(venta.getMetodoPago());
        response.setEstado(venta.getEstado());

        List<VentaDetalleResponse> detallesResponse =
                venta.getDetalles().stream().map(detalle -> {

                    VentaDetalleResponse detalleResponse =
                            new VentaDetalleResponse();

                    detalleResponse.setIdDetalle(detalle.getIdDetalle());
                    detalleResponse.setJuegoId(
                            detalle.getJuego().getIdJuego());
                    detalleResponse.setNombreJuego(
                            detalle.getJuego().getNombre());
                    detalleResponse.setCantidad(detalle.getCantidad());
                    detalleResponse.setPrecioUnitario(
                            detalle.getPrecioUnitario());
                    detalleResponse.setSubtotal(detalle.getSubtotal());

                    return detalleResponse;

                }).toList();

        response.setDetalles(detallesResponse);

        return response;
    }
}