
package com.tecnm.merida.videogamestore.web;

import com.tecnm.merida.videogamestore.dto.LoginRequest;
import com.tecnm.merida.videogamestore.dto.TokenResponse;
import com.tecnm.merida.videogamestore.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(
            summary = "Iniciar sesión",
            description = "Autentica a un cliente mediante su correo y contraseña y devuelve un token JWT."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Inicio de sesión exitoso",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = TokenResponse.class),
                            examples = @ExampleObject(
                                    value = "{\"accessToken\":\"JWT_TOKEN\",\"tokenType\":\"Bearer\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos de inicio de sesión inválidos"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Correo o contraseña incorrectos"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "El cliente se encuentra inactivo"
            )
    })
    @PostMapping("/login")
    public TokenResponse login(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Credenciales del cliente",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = LoginRequest.class),
                            examples = @ExampleObject(
                                    value = "{\"correo\":\"cliente@ejemplo.com\",\"password\":\"TuContraseña123\"}"
                            )
                    )
            )
            @Valid @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}
