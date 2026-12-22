package com.dulcesalgados.api.business;

import com.dulcesalgados.api.infrastructure.entity.Produto;
import com.dulcesalgados.api.infrastructure.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public Produto cadastrar(Produto produto) {
        if (produto.getPrecoUnidade() == null
                || produto.getPrecoUnidade().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero");
        }
        if (produto.getEstoque() == null || produto.getEstoque() < 0) {
            throw new IllegalArgumentException("Informe um estoque igual ou maior que zero");
        }
        produto.setAtivo(true);
        return produtoRepository.save(produto);
    }

    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));
    }

    public Produto desativar(Long id) {
        Produto produto = buscarPorId(id);
        produto.setAtivo(false);
        return produtoRepository.save(produto);
    }
}


