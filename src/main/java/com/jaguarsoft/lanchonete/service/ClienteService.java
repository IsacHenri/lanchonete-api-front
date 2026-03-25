package com.jaguarsoft.lanchonete.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.jaguarsoft.lanchonete.entity.Cliente;
import com.jaguarsoft.lanchonete.enums.Role;
import com.jaguarsoft.lanchonete.repository.ClienteRepository;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    // Cadastro
    public Cliente cadastrar(Cliente cliente) {

        clienteRepository.findByEmail(cliente.getEmail())
                .ifPresent(c -> {
                    throw new RuntimeException("Email já cadastrado");
                });
        cliente.setSenha(passwordEncoder.encode(cliente.getSenha()));
        cliente.setRole(Role.ROLE_CLIENTE);

        return clienteRepository.save(cliente);
    }
    
    public String excluir(Long id) {
    	Cliente cliente = clienteRepository.findById(id)
    	.orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    	clienteRepository.delete(cliente);
    	return "Cliente excluido";
    }

    // Buscar por email
    public Cliente buscarPorEmail(String email) {
        return clienteRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }
}