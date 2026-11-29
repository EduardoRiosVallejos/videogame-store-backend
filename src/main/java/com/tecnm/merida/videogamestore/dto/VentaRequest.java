package com.tecnm.merida.videogamestore.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class VentaRequest {

    @NotNull(message = "El ID del cliente es obligatorio")
    private Long clienteId;

    @NotBlank(message = "El método de pago es obligatorio")
    @Size(max = 50)
    private String metodoPago;

    @NotEmpty(message = "La venta debe contener al menos un juego")
    @Valid
    private List<VentaDetalleRequest> detalles;

    public VentaRequest() {
    }

    // Getters y setters

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public List<VentaDetalleRequest> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<VentaDetalleRequest> detalles) {
        this.detalles = detalles;
    }
}