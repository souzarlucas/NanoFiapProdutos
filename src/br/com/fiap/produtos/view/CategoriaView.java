package br.com.fiap.produtos.view;

import br.com.fiap.produtos.model.Categoria;
import br.com.fiap.produtos.repository.CategoriaCollectionRepository;
import javax.swing.JOptionPane;

public class CategoriaView {

    public static Categoria select(Categoria categoria) {
        Categoria ret = (Categoria) JOptionPane.showInputDialog(
            null,
            "Selecione uma categoria",
            "Menu",
            JOptionPane.QUESTION_MESSAGE,
            null,
            CategoriaCollectionRepository.findAll().toArray(),
            categoria);
        return ret;
    }

    public static Categoria form() {
        String nome = JOptionPane.showInputDialog("Informe o nome da Categoria");
        return new Categoria(nome);
    }

    public static void sucesso(Categoria categoria) {
        JOptionPane.showMessageDialog(null, "Categoria " + categoria.getNome() + " salva com sucesso!");
    }
}
