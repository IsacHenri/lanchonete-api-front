package com.jaguarsoft.lanchonete.controller;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.jaguarsoft.lanchonete.entity.Cliente;
import com.jaguarsoft.lanchonete.service.ClienteService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final ClienteService clienteService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Cliente cliente = clienteService.buscarPorEmail(request.getEmail());

        if (!passwordEncoder.matches(request.getSenha(), cliente.getSenha())) {
            return ResponseEntity.status(401).body("Senha inválida");
        }

        return ResponseEntity.ok(cliente);
    }

    @Data
    static class LoginRequest {
        private String email;
        private String senha;
    }
}
