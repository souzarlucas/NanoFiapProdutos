package br.com.fiap.produtos.repository;

import br.com.fiap.produtos.model.Categoria;
import java.util.List;
import java.util.ArrayList;

public class CategoriaCollectionRepository {
    
    private static final List<Categoria> categorias = new ArrayList<>();

    static {
        categorias.add(new Categoria(1L, "Eletrônicos"));
        categorias.add(new Categoria(2L, "Celulares"));
        categorias.add(new Categoria(3L, "Livros"));
    }

    public static List<Categoria> findAll() {
        return categorias;
    }

    public static Categoria findById(Long id) {
        return categorias.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static Categoria save(Categoria categoria) {
        if (!categorias.contains(categoria)) {
            categoria.setId((long) categorias.size() + 1);
            categorias.add(categoria);
            return categoria;
        } else {
            return null;
        }
    }
}
