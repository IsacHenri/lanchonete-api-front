package com.jaguarsoft.lanchonete.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.jaguarsoft.lanchonete.entity.Pedido;
import com.jaguarsoft.lanchonete.enums.StatusPedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // Buscar pedidos por cliente
    List<Pedido> findByClienteId(Long clienteId);

    // Buscar por status (admin usa muito)
    List<Pedido> findByStatus(StatusPedido status);

}
