package com.jaguarsoft.lanchonete.dto;

import lombok.Data;
import java.util.List;

@Data
public class PedidoRequestDTO {

    private Long clienteId;
    private List<ItemPedidoDTO> itens;
    private String tipoEntrega;
    private String observacao;
}