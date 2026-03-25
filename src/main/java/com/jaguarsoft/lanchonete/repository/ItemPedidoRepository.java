package com.jaguarsoft.lanchonete.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jaguarsoft.lanchonete.entity.ItemPedido;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {
}