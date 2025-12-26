package br.com.fiap.produtos.repository;

import br.com.fiap.produtos.model.Produto;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class ProdutoCollectionRepository {
    
    private static final List<Produto> produtos = new ArrayList<>();

    public static Produto save(Produto produto) {
        if (!produtos.contains(produto)) {
            produto.setId((long) produtos.size() + 1);
            produto.setDataCadastro(LocalDateTime.now());
            produtos.add(produto);
            return produto;
        }
        return null;
    }

    public static List<Produto> findAll() {
        return produtos;
    }

    public static Produto findById(Long id) {
        return produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
    
    public static List<Produto> findByCategoria(String nomeCategoria) {
         return produtos.stream()
             .filter(p -> p.getCategoria().getNome().equalsIgnoreCase(nomeCategoria))
             .collect(Collectors.toList());
    }
}
