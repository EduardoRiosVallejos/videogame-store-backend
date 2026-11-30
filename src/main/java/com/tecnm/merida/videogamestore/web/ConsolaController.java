
package com.tecnm.merida.videogamestore.web;

import com.tecnm.merida.videogamestore.dto.ConsolaRequest;
import com.tecnm.merida.videogamestore.persistence.entity.Consola;
import com.tecnm.merida.videogamestore.service.ConsolaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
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
        name = "Consolas",
        description = "Operaciones para administrar las consolas de videojuegos"
)
@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/api/consolas")
public class ConsolaController {

    private final ConsolaService consolaService;

    public ConsolaController(ConsolaService consolaService) {
        this.consolaService = consolaService;
    }

    @Operation(
            summary = "Consultar todas las consolas",
            description = "Obtiene la lista de consolas registradas."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Lista de consolas obtenida correctamente"
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido")
    })
    @GetMapping
    public List<Consola> obtenerTodas() {
        return consolaService.obtenerTodas();
    }

    @Operation(
            summary = "Consultar consola por ID",
            description = "Busca una consola mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Consola encontrada",
                    content = @Content(
                            schema = @Schema(implementation = Consola.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Consola no encontrada")
    })
    @GetMapping("/{id}")
    public Consola obtenerPorId(
            @Parameter(description = "Identificador de la consola", example = "1")
            @PathVariable Long id) {
        return consolaService.obtenerPorId(id);
    }

    @Operation(
            summary = "Registrar una consola",
            description = "Registra una nueva consola en el catálogo."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Consola registrada correctamente",
                    content = @Content(
                            schema = @Schema(implementation = Consola.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Consola guardar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos de la consola que se desea registrar",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ConsolaRequest.class),
                            examples = @ExampleObject(
                                    value = "{\"nombre\":\"PlayStation 5\",\"fabricante\":\"Sony\",\"generacion\":\"Novena\",\"fechaLanzamiento\":\"2020-11-12\",\"descripcion\":\"Consola de videojuegos de sobremesa\"}"
                            )
                    )
            )
            @Valid @RequestBody ConsolaRequest request) {
        return consolaService.guardar(request);
    }

    @Operation(
            summary = "Actualizar una consola",
            description = "Actualiza los datos de una consola existente."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Consola actualizada correctamente",
                    content = @Content(
                            schema = @Schema(implementation = Consola.class)
                    )
            ),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Consola no encontrada")
    })
    @PutMapping("/{id}")
    public Consola actualizar(
            @Parameter(description = "Identificador de la consola", example = "1")
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Nuevos datos de la consola",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ConsolaRequest.class),
                            examples = @ExampleObject(
                                    value = "{\"nombre\":\"PlayStation 5 Slim\",\"fabricante\":\"Sony\",\"generacion\":\"Novena\",\"fechaLanzamiento\":\"2020-11-12\",\"descripcion\":\"Versión Slim de PlayStation 5\"}"
                            )
                    )
            )
            @Valid @RequestBody ConsolaRequest request) {
        return consolaService.actualizar(id, request);
    }

    @Operation(
            summary = "Eliminar una consola",
            description = "Elimina una consola mediante su identificador."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Consola eliminada correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado"),
            @ApiResponse(responseCode = "403", description = "Acceso prohibido"),
            @ApiResponse(responseCode = "404", description = "Consola no encontrada")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(
            @Parameter(description = "Identificador de la consola", example = "1")
            @PathVariable Long id) {
        consolaService.eliminar(id);
    }
}
