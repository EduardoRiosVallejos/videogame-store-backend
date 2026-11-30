
package com.tecnm.merida.videogamestore.web;

import com.tecnm.merida.videogamestore.dto.ClienteRequest;
import com.tecnm.merida.videogamestore.dto.ClienteResponse;
import com.tecnm.merida.videogamestore.service.ClienteService;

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
        name = "Clientes",
        description = "Operaciones para administrar los clientes de la tienda"
)
@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @Operation(
            summary = "Consultar todos los clientes",
            description = "Obtiene la lista de clientes registrados."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de clientes obtenida correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = ClienteResponse.class)
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido")
    })
    @GetMapping
    public List<ClienteResponse> obtenerTodos() {
        return clienteService.obtenerTodos();
    }

    @Operation(
            summary = "Consultar cliente por ID",
            description = "Busca un cliente mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cliente encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ClienteResponse.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    })
    @GetMapping("/{id}")
    public ClienteResponse obtenerPorId(
            @Parameter(description = "Identificador del cliente", example = "1")
            @PathVariable Long id) {
        return clienteService.obtenerPorId(id);
    }

    @Operation(
            summary = "Registrar un cliente",
            description = "Registra un nuevo cliente. La contraseña se almacena utilizando BCrypt."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Cliente registrado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ClienteResponse.class),
                            examples = @ExampleObject(
                                    value = "{\"idCliente\":1,\"nombre\":\"Juan Perez\",\"correo\":\"juan@ejemplo.com\",\"telefono\":\"9991234567\",\"estado\":true}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "409", description = "El correo ya está registrado")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClienteResponse guardar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del nuevo cliente",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ClienteRequest.class),
                            examples = @ExampleObject(
                                    value = "{\"nombre\":\"Juan Perez\",\"correo\":\"juan@ejemplo.com\",\"password\":\"Password123\",\"telefono\":\"9991234567\"}"
                            )
                    )
            )
            @Valid @RequestBody ClienteRequest request) {
        return clienteService.guardar(request);
    }

    @Operation(
            summary = "Actualizar un cliente",
            description = "Actualiza los datos de un cliente existente."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cliente actualizado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ClienteResponse.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
            @ApiResponse(responseCode = "409", description = "El correo ya está registrado por otro cliente")
    })
    @PutMapping("/{id}")
    public ClienteResponse actualizar(
            @Parameter(description = "Identificador del cliente", example = "1")
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Nuevos datos del cliente",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ClienteRequest.class),
                            examples = @ExampleObject(
                                    value = "{\"nombre\":\"Juan Perez Actualizado\",\"correo\":\"juan@ejemplo.com\",\"password\":\"Password123\",\"telefono\":\"9991234567\"}"
                            )
                    )
            )
            @Valid @RequestBody ClienteRequest request) {
        return clienteService.actualizar(id, request);
    }

    @Operation(
            summary = "Eliminar un cliente",
            description = "Elimina un cliente mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Cliente eliminado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(
            @Parameter(description = "Identificador del cliente", example = "1")
            @PathVariable Long id) {
        clienteService.eliminar(id);
    }
}
