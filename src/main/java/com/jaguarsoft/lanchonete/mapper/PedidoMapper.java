package com.jaguarsoft.lanchonete.mapper;

import com.jaguarsoft.lanchonete.dto.*;
import com.jaguarsoft.lanchonete.entity.*;

import java.util.stream.Collectors;

public class PedidoMapper {

    public static PedidoResponseDTO toDTO(Pedido pedido) {

        return PedidoResponseDTO.builder()
                .id(pedido.getId())
                .data(pedido.getData())
                .nomeCliente(pedido.getCliente().getNome())
                .tipoEntrega(pedido.getTipoEntrega().name())
                .status(pedido.getStatus().name())
                .total(pedido.getTotal())
                .itens(
                        pedido.getItens().stream()
                                .map(item -> ItemPedidoResponseDTO.builder()
                                        .nomeProduto(item.getProduto().getNome())
                                        .quantidade(item.getQuantidade())
                                        .precoUnitario(item.getPrecoUnitario())
                                        .build()
                                ).collect(Collectors.toList())
                )
                .build();
    }
}