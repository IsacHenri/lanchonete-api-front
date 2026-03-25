package com.jaguarsoft.lanchonete.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class PedidoResponseDTO {

    private Long id;
    private LocalDateTime data;
    private String nomeCliente;
    private String tipoEntrega;
    private String status;
    private BigDecimal total;
    private List<ItemPedidoResponseDTO> itens;
}