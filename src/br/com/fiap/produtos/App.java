package br.com.fiap.produtos;

import br.com.fiap.produtos.model.Categoria;
import br.com.fiap.produtos.model.Produto;
import br.com.fiap.produtos.repository.CategoriaCollectionRepository;
import br.com.fiap.produtos.repository.ProdutoCollectionRepository;
import br.com.fiap.produtos.view.CategoriaView;
import br.com.fiap.produtos.view.Opcao;
import br.com.fiap.produtos.view.OpcaoView;
import br.com.fiap.produtos.view.ProdutoView;
import java.util.List;
import javax.swing.JOptionPane;

public class App {

    public static void main(String[] args) {
        Opcao opcao; // Sem o " = null"
        do {
            opcao = OpcaoView.select();
            switch (opcao) {
                case CADASTRAR_CATEGORIA -> cadastrarCategoria();
                case CADASTRAR_PRODUTO -> cadastrarProduto();
                case ALTERAR_PRODUTO -> alterarProduto();
                case CONSULTAR_PRODUTO_POR_ID -> consultarProdutoPorId();
                case CONSULTAR_PRODUTO_POR_CATEGORIA -> consultarProdutoPorCategoria();
                case ENCERRAR_SISTEMA -> System.exit(0);
            }
        } while (opcao != Opcao.ENCERRAR_SISTEMA);
    }

    private static void cadastrarCategoria() {
        Categoria categoria = CategoriaView.form();
        CategoriaCollectionRepository.save(categoria);
        CategoriaView.sucesso(categoria);
    }

    private static void cadastrarProduto() {
        Produto produto = ProdutoView.form();
        ProdutoCollectionRepository.save(produto);
        ProdutoView.sucesso(produto);
    }
    
    private static void alterarProduto() {
        String idStr = JOptionPane.showInputDialog("ID do Produto para alterar:");
        Long id = Long.valueOf(idStr);
        Produto produto = ProdutoCollectionRepository.findById(id);
        if(produto != null) {
            ProdutoView.update(produto);
        } else {
            JOptionPane.showMessageDialog(null, "Produto não encontrado");
        }
    }

    private static void consultarProdutoPorId() {
        String idStr = JOptionPane.showInputDialog("ID do Produto:");
        Long id = Long.valueOf(idStr);
        Produto produto = ProdutoCollectionRepository.findById(id);
        if (produto != null) {
            ProdutoView.show(produto);
        } else {
            JOptionPane.showMessageDialog(null, "Produto não encontrado");
        }
    }
    
    private static void consultarProdutoPorCategoria() {
        Categoria cat = CategoriaView.select(null);
        if(cat != null) {
            List<Produto> lista = ProdutoCollectionRepository.findByCategoria(cat.getNome());
            if(lista.isEmpty()) {
                 JOptionPane.showMessageDialog(null, "Nenhum produto nesta categoria");
            } else {
                StringBuilder sb = new StringBuilder();
                for(Produto p : lista) sb.append(p).append("\n");
                JOptionPane.showMessageDialog(null, sb.toString());
            }
        }
    }
}
