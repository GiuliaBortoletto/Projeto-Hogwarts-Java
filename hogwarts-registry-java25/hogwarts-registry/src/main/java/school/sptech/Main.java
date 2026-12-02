package school.sptech;

import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaCadastro(new PessoaDAO()).setVisible(true));
    }
}
