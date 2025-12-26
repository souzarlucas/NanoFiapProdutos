package br.com.fiap.produtos.view;

import br.com.fiap.produtos.model.Categoria;
import br.com.fiap.produtos.model.Produto;
import java.awt.HeadlessException;
import java.math.BigDecimal;
import javax.swing.JOptionPane;

public class ProdutoView {

    public static Produto form() {
        Categoria categoria = null;
        do {
            categoria = CategoriaView.select(null);
        } while (categoria == null);

        String nome = "";
        do {
            nome = JOptionPane.showInputDialog("Nome do Produto");
            if (nome.length() < 3) JOptionPane.showMessageDialog(null, "Nome deve ter min. 3 letras");
        } while (nome.length() < 3);

        String descricao = "";
        do {
            descricao = JOptionPane.showInputDialog("Descrição do Produto");
            if (descricao.length() < 5) JOptionPane.showMessageDialog(null, "Descrição deve ter min. 5 letras");
        } while (descricao.length() < 5);

        BigDecimal preco = null;
        do {
            try {
                preco = new BigDecimal(JOptionPane.showInputDialog("Preço"));
            } catch (HeadlessException e) {
                preco = BigDecimal.ZERO;
            }
        } while (preco.compareTo(BigDecimal.ZERO) <= 0);

        return new Produto().setCategoria(categoria).setNome(nome).setDescricao(descricao).setPreco(preco);
    }
    
    public static void update(Produto produto) {
         // Implementação simplificada de atualização
         String nome = JOptionPane.showInputDialog("Novo nome", produto.getNome());
         produto.setNome(nome);
         // (Pode adicionar outros campos aqui se quiser)
    }

    public static void sucesso(Produto produto) {
        JOptionPane.showMessageDialog(null, "Produto " + produto.getNome() + " salvo com sucesso!");
    }
    
    public static void show(Produto produto) {
        JOptionPane.showMessageDialog(null, produto.toString());
    }
}
