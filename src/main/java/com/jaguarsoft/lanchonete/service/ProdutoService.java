package com.jaguarsoft.lanchonete.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jaguarsoft.lanchonete.entity.Produto;
import com.jaguarsoft.lanchonete.repository.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    // Criar produto
    public Produto criar(Produto produto) {
        produto.setId(null);
        produto.setAtivo(true);
        return produtoRepository.save(produto);
    }

    // Listar produtos ativos
    public List<Produto> listarAtivos() {
        return produtoRepository.findByAtivoTrue();
    }

    // Atualizar produto
    public Produto atualizar(Long id, Produto produtoAtualizado) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        produto.setNome(produtoAtualizado.getNome());
        produto.setDescricao(produtoAtualizado.getDescricao());
        produto.setPreco(produtoAtualizado.getPreco());
        produto.setCategoria(produtoAtualizado.getCategoria());

        return produtoRepository.save(produto);
    }

    // Desativar produto
    public void desativar(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        produto.setAtivo(false);
        produtoRepository.save(produto);
    }
}