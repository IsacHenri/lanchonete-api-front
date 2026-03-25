package com.jaguarsoft.lanchonete.security;

import com.jaguarsoft.lanchonete.entity.Cliente;
import com.jaguarsoft.lanchonete.entity.Admin;
import com.jaguarsoft.lanchonete.repository.ClienteRepository;
import com.jaguarsoft.lanchonete.repository.AdminRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final ClienteRepository clienteRepository;
    private final AdminRepository adminRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    	
    	System.out.println("Este e-mail esta chegando aqui:" + email);
        Cliente cliente = clienteRepository.findByEmail(email).orElse(null);
        System.out.println("Este usuario se chama:" + cliente.getNome() + "/n E a sua senha é:" + cliente.getSenha() + "Sua role é:" + cliente.getRole());
        if (cliente != null) {
            return new CustomUserDetails(
                    cliente.getEmail(),
                    cliente.getSenha(),
                    cliente.getRole().name()
            );
        }

        Admin admin = adminRepository.findByEmail(email).orElse(null);
        if (admin != null) {
            return new CustomUserDetails(
                    admin.getEmail(),
                    admin.getSenha(),
                    admin.getRole().name()
            );
        }

        throw new UsernameNotFoundException("Usuário não encontrado");
    }
}