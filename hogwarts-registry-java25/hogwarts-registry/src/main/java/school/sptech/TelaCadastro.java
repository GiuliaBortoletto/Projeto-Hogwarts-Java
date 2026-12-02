package school.sptech;

import javax.swing.*;
import java.awt.*;
import java.util.*;
public class TelaCadastro extends JFrame {
    private final RepositorioPessoa repositorio;
    private final JComboBox<String> tipo = new JComboBox<>(new String[]{"Trouxa", "Aluno", "Professor", "Funcionario"});
    private final JPanel campos = new JPanel(new GridLayout(0, 2, 8, 8));
    private final Map<String, JComponent> entradas = new LinkedHashMap<>();
    private final JTextArea resultado = new JTextArea(8, 60);
    public TelaCadastro(RepositorioPessoa repositorio) {
        super("Hogwarts Registry");
        this.repositorio = repositorio;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(850, 700);
        setLocationRelativeTo(null);
        JPanel topo = new JPanel();
        topo.add(new JLabel("Tipo de pessoa:")); topo.add(tipo);
        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(campos), BorderLayout.CENTER);
        JPanel rodape = new JPanel(new BorderLayout());
        JPanel botoes = new JPanel();
        JButton salvar = new JButton("Cadastrar"); JButton listar = new JButton("Consultar cadastros");
        botoes.add(salvar); botoes.add(listar); rodape.add(botoes, BorderLayout.NORTH);
        resultado.setEditable(false); resultado.setLineWrap(true); resultado.setWrapStyleWord(true);
        rodape.add(new JScrollPane(resultado), BorderLayout.CENTER); add(rodape, BorderLayout.SOUTH);
        tipo.addActionListener(e -> montar()); salvar.addActionListener(e -> cadastrar()); listar.addActionListener(e -> listar());
        montar();
    }
    private void campo(String nome, JComponent entrada) { campos.add(new JLabel(nome)); campos.add(entrada); entradas.put(nome, entrada); }
    private void texto(String nome) { campo(nome, new JTextField()); }
    private void montar() {
        campos.removeAll(); entradas.clear();
        texto("Nome"); texto("Idade"); texto("Gênero");
        if (tipo.getSelectedItem().equals("Trouxa")) {
            texto("Profissão"); campo("Sabe sobre magia", new JCheckBox()); texto("Hobbie"); campo("Ceticismo", new JSpinner(new SpinnerNumberModel(1,1,10,1)));
        } else {
            texto("Patrono"); campo("Casa", new JComboBox<>(Casa.values())); texto("Núcleo da varinha"); campo("Sangue", new JComboBox<>(Sangue.values())); texto("Pet"); texto("Bicho-papão"); campo("Comensal da Morte", new JCheckBox());
            switch ((String) tipo.getSelectedItem()) {
                case "Aluno" -> campo("Ano escolar", new JSpinner(new SpinnerNumberModel(1,1,7,1)));
                case "Professor" -> texto("Disciplina");
                case "Funcionario" -> texto("Cargo");
            }
        }
        campos.revalidate(); campos.repaint();
    }
    private String valor(String nome) { return ((JTextField) entradas.get(nome)).getText().trim(); }
    private boolean marcado(String nome) { return ((JCheckBox) entradas.get(nome)).isSelected(); }
    private int numero(String nome) { return (Integer) ((JSpinner) entradas.get(nome)).getValue(); }
    private void cadastrar() {
        try {
            String nome = valor("Nome"), genero = valor("Gênero"); int idade = Integer.parseInt(valor("Idade"));
            Pessoa pessoa;
            if (tipo.getSelectedItem().equals("Trouxa")) pessoa = new Trouxa(nome, idade, genero, valor("Profissão"), marcado("Sabe sobre magia"), valor("Hobbie"), numero("Ceticismo"));
            else {
                String patrono = valor("Patrono"), nucleo = valor("Núcleo da varinha"), pet = valor("Pet"), bicho = valor("Bicho-papão");
                Casa casa = (Casa) ((JComboBox<?>) entradas.get("Casa")).getSelectedItem(); Sangue sangue = (Sangue) ((JComboBox<?>) entradas.get("Sangue")).getSelectedItem(); boolean comensal = marcado("Comensal da Morte");
                pessoa = switch ((String) tipo.getSelectedItem()) {
                    case "Aluno" -> new Aluno(nome, idade, genero, patrono, casa, nucleo, sangue, pet, bicho, comensal, numero("Ano escolar"));
                    case "Professor" -> new Professor(nome, idade, genero, patrono, casa, nucleo, sangue, pet, bicho, comensal, valor("Disciplina"));
                    default -> new Funcionario(nome, idade, genero, patrono, casa, nucleo, sangue, pet, bicho, comensal, valor("Cargo"));
                };
            }
            repositorio.cadastrar(pessoa); JOptionPane.showMessageDialog(this, "Cadastro realizado!"); montar(); listar();
        } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE); }
    }
    private void listar() {
        try { resultado.setText(String.join("\n\n", repositorio.listar())); }
        catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE); }
    }
}
