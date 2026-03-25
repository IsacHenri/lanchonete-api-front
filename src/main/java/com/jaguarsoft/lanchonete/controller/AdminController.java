package com.jaguarsoft.lanchonete.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jaguarsoft.lanchonete.entity.Pedido;
import com.jaguarsoft.lanchonete.enums.StatusPedido;
import com.jaguarsoft.lanchonete.repository.PedidoRepository;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PedidoRepository pedidoRepository;

    // GET /admin/pedidos
    @GetMapping("/pedidos")
    public ResponseEntity<List<Pedido>> listarPedidos() {
        return ResponseEntity.ok(pedidoRepository.findAll());
    }

    // PUT /admin/pedidos/{id}/status
    @PutMapping("/pedidos/{id}/status")
    public ResponseEntity<Pedido> atualizarStatus(@PathVariable Long id,
                                                  @RequestParam StatusPedido status) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        pedido.setStatus(status);

        return ResponseEntity.ok(pedidoRepository.save(pedido));
    }
}