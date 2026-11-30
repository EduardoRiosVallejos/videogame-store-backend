
package com.tecnm.merida.videogamestore.web;

import com.tecnm.merida.videogamestore.dto.VentaRequest;
import com.tecnm.merida.videogamestore.dto.VentaResponse;
import com.tecnm.merida.videogamestore.service.VentaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Ventas",
        description = "Operaciones para registrar y consultar ventas con sus detalles"
)
@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @Operation(
            summary = "Registrar una venta",
            description = "Registra una venta con sus detalles, calcula automáticamente los subtotales y el total, y actualiza el inventario."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Venta registrada correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = VentaResponse.class),
                            examples = @ExampleObject(
                                    value = "{\"idVenta\":1,\"clienteId\":1,\"nombreCliente\":\"Juan Perez\",\"fechaVenta\":\"2026-11-30T15:30:00\",\"total\":2598.00,\"metodoPago\":\"Tarjeta\",\"estado\":\"COMPLETADA\",\"detalles\":[{\"idDetalle\":1,\"juegoId\":1,\"nombreJuego\":\"God of War Ragnarök\",\"cantidad\":2,\"precioUnitario\":1299.00,\"subtotal\":2598.00}]}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Datos de la venta inválidos"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Cliente o juego no encontrado"),
            @ApiResponse(responseCode = "409", description = "Cliente inactivo o stock insuficiente")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VentaResponse registrar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos de la venta y lista de juegos que forman el detalle",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = VentaRequest.class),
                            examples = @ExampleObject(
                                    value = "{\"clienteId\":1,\"metodoPago\":\"Tarjeta\",\"detalles\":[{\"juegoId\":1,\"cantidad\":2},{\"juegoId\":2,\"cantidad\":1}]}"
                            )
                    )
            )
            @Valid @RequestBody VentaRequest request) {

        return ventaService.registrar(request);
    }

    @Operation(
            summary = "Consultar todas las ventas",
            description = "Obtiene todas las ventas registradas, incluyendo sus detalles."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de ventas obtenida correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = VentaResponse.class)
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido")
    })
    @GetMapping
    public List<VentaResponse> obtenerTodas() {
        return ventaService.obtenerTodas();
    }

    @Operation(
            summary = "Consultar venta por ID",
            description = "Obtiene una venta específica junto con sus detalles."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Venta encontrada",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = VentaResponse.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Venta no encontrada")
    })
    @GetMapping("/{id}")
    public VentaResponse obtenerPorId(
            @Parameter(
                    description = "Identificador de la venta",
                    example = "1"
            )
            @PathVariable Long id) {

        return ventaService.obtenerPorId(id);
    }
}
