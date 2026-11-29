
package com.tecnm.merida.videogamestore.service;

import com.tecnm.merida.videogamestore.dto.LoginRequest;
import com.tecnm.merida.videogamestore.dto.TokenResponse;
import com.tecnm.merida.videogamestore.persistence.entity.Cliente;
import com.tecnm.merida.videogamestore.persistence.repository.ClienteRepository;
import com.tecnm.merida.videogamestore.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            ClienteRepository clienteRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public TokenResponse login(LoginRequest request) {

        Cliente cliente = clienteRepository.findByCorreo(request.getCorreo())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Correo o contraseña incorrectos"
                ));

        if (!passwordEncoder.matches(
                request.getPassword(),
                cliente.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Correo o contraseña incorrectos"
            );
        }

        if (!Boolean.TRUE.equals(cliente.getEstado())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "El cliente se encuentra inactivo"
            );
        }

        String token = jwtService.generarToken(cliente.getCorreo());

        return new TokenResponse(token);
    }
}
