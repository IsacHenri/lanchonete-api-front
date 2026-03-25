package com.jaguarsoft.lanchonete.controller;

import com.jaguarsoft.lanchonete.dto.PedidoRequestDTO;
import com.jaguarsoft.lanchonete.dto.PedidoResponseDTO;
import com.jaguarsoft.lanchonete.mapper.PedidoMapper;
import com.jaguarsoft.lanchonete.service.PedidoService;
import com.jaguarsoft.lanchonete.repository.PedidoRepository;
import com.jaguarsoft.lanchonete.entity.Pedido;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;
    private final PedidoRepository pedidoRepository;

    // POST /pedidos
    @PostMapping
    public ResponseEntity<PedidoResponseDTO> criar(@RequestBody PedidoRequestDTO dto) {

        Pedido pedido = pedidoService.criarPedido(dto);

        return ResponseEntity.ok(PedidoMapper.toDTO(pedido));
    }

    // GET /pedidos/{clienteId}
    @GetMapping("/{clienteId}")
    public ResponseEntity<List<PedidoResponseDTO>> listarPorCliente(@PathVariable Long clienteId) {

        List<PedidoResponseDTO> pedidos = pedidoRepository.findByClienteId(clienteId)
                .stream()
                .map(PedidoMapper::toDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(pedidos);
    }
}