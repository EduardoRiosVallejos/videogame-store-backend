
package com.tecnm.merida.videogamestore.web;

import com.tecnm.merida.videogamestore.dto.LoginRequest;
import com.tecnm.merida.videogamestore.dto.TokenResponse;
import com.tecnm.merida.videogamestore.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
