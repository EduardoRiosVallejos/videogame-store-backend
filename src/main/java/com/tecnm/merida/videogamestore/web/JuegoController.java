
package com.tecnm.merida.videogamestore.web;

import com.tecnm.merida.videogamestore.dto.JuegoRequest;
import com.tecnm.merida.videogamestore.persistence.entity.Juego;
import com.tecnm.merida.videogamestore.service.JuegoService;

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
        name = "Juegos",
        description = "Operaciones para administrar el catálogo de videojuegos"
)
@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/api/juegos")
public class JuegoController {

    private final JuegoService juegoService;

    public JuegoController(JuegoService juegoService) {
        this.juegoService = juegoService;
    }

    @Operation(
            summary = "Consultar todos los juegos",
            description = "Obtiene la lista de videojuegos registrados."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de juegos obtenida correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(implementation = Juego.class)
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido")
    })
    @GetMapping
    public List<Juego> obtenerTodos() {
        return juegoService.obtenerTodos();
    }

    @Operation(
            summary = "Consultar juego por ID",
            description = "Busca un videojuego mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Juego encontrado",
                    content = @Content(
                            schema = @Schema(implementation = Juego.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Juego no encontrado")
    })
    @GetMapping("/{id}")
    public Juego obtenerPorId(
            @Parameter(description = "Identificador del juego", example = "1")
            @PathVariable Long id) {
        return juegoService.obtenerPorId(id);
    }

    @Operation(
            summary = "Registrar un juego",
            description = "Registra un videojuego y lo relaciona con una consola existente."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Juego registrado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Juego.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Consola no encontrada")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Juego guardar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos del videojuego que se desea registrar",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = JuegoRequest.class),
                            examples = @ExampleObject(
                                    value = "{\"nombre\":\"God of War Ragnarök\",\"genero\":\"Acción/Aventura\",\"clasificacion\":\"M\",\"precio\":1299.00,\"stock\":15,\"consolaId\":1}"
                            )
                    )
            )
            @Valid @RequestBody JuegoRequest request) {
        return juegoService.guardar(request);
    }

    @Operation(
            summary = "Actualizar un juego",
            description = "Actualiza los datos de un videojuego existente."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Juego actualizado correctamente",
                    content = @Content(
                            schema = @Schema(implementation = Juego.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Juego o consola no encontrados")
    })
    @PutMapping("/{id}")
    public Juego actualizar(
            @Parameter(description = "Identificador del juego", example = "1")
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Nuevos datos del videojuego",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = JuegoRequest.class),
                            examples = @ExampleObject(
                                    value = "{\"nombre\":\"God of War Ragnarök\",\"genero\":\"Acción/Aventura\",\"clasificacion\":\"M\",\"precio\":1199.00,\"stock\":20,\"consolaId\":1}"
                            )
                    )
            )
            @Valid @RequestBody JuegoRequest request) {
        return juegoService.actualizar(id, request);
    }

    @Operation(
            summary = "Eliminar un juego",
            description = "Elimina un videojuego mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Juego eliminado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Juego no encontrado")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(
            @Parameter(description = "Identificador del juego", example = "1")
            @PathVariable Long id) {
        juegoService.eliminar(id);
    }
}
