package com.jaguarsoft.lanchonete.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.jaguarsoft.lanchonete.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByEmail(String email);

}