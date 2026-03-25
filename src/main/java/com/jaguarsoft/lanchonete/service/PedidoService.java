package com.jaguarsoft.lanchonete.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.jaguarsoft.lanchonete.dto.ItemPedidoDTO;
import com.jaguarsoft.lanchonete.dto.PedidoRequestDTO;
import com.jaguarsoft.lanchonete.entity.Cliente;
import com.jaguarsoft.lanchonete.entity.ItemPedido;
import com.jaguarsoft.lanchonete.entity.Pedido;
import com.jaguarsoft.lanchonete.entity.Produto;
import com.jaguarsoft.lanchonete.enums.StatusPedido;
import com.jaguarsoft.lanchonete.enums.TipoEntrega;
import com.jaguarsoft.lanchonete.repository.ClienteRepository;
import com.jaguarsoft.lanchonete.repository.PedidoRepository;
import com.jaguarsoft.lanchonete.repository.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    @Transactional
    public Pedido criarPedido(PedidoRequestDTO dto) {

        // Buscar cliente
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setData(LocalDateTime.now());
        pedido.setStatus(StatusPedido.PENDENTE);
        pedido.setTipoEntrega(TipoEntrega.valueOf(dto.getTipoEntrega()));
        pedido.setObservacao(dto.getObservacao());

        List<ItemPedido> itens = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (ItemPedidoDTO itemDTO : dto.getItens()) {

            Produto produto = produtoRepository.findById(itemDTO.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            if (!produto.getAtivo()) {
                throw new RuntimeException("Produto inativo: " + produto.getNome());
            }

            ItemPedido item = new ItemPedido();
            item.setProduto(produto);
            item.setQuantidade(itemDTO.getQuantidade());
            item.setPrecoUnitario(produto.getPreco());
            item.setPedido(pedido);

            BigDecimal subtotal = produto.getPreco()
                    .multiply(BigDecimal.valueOf(itemDTO.getQuantidade()));

            total = total.add(subtotal);

            itens.add(item);
        }

        pedido.setItens(itens);
        pedido.setTotal(total);

        return pedidoRepository.save(pedido);
    }
}