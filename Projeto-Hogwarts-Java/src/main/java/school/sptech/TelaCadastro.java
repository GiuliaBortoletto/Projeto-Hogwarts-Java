
package school.sptech;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class TelaCadastro extends JFrame {

    private static final Color FUNDO = Color.decode("#172622");
    private static final Color LATERAL = Color.decode("#101E1C");
    private static final Color PAINEL = Color.decode("#1D2D27");
    private static final Color CAMPO = Color.decode("#14221D");
    private static final Color DOURADO = Color.decode("#D6B676");
    private static final Color TEXTO = Color.decode("#F0E4C7");
    private static final Color SECUNDARIO = Color.decode("#A3B3A6");
    private static final Color BORDA = Color.decode("#435247");

    private final RepositorioPessoa repositorio;

    private final Map<String, JComponent> entradas =
            new LinkedHashMap<>();

    private final JComboBox<String> tipo = new JComboBox<>(
            new String[]{"Trouxa", "Aluno", "Professor", "Funcionario"}
    );

    private final CardLayout navegacao = new CardLayout();
    private final JPanel conteudo = new JPanel(navegacao);

    private final JPanel camposEspecificos = new JPanel();
    private final JLabel tituloEspecifico = new JLabel();

    private final JTextArea resultado = new JTextArea();

    private JButton menuCadastro;
    private JButton menuConsulta;

    public TelaCadastro(RepositorioPessoa repositorio) {
        super("Hogwarts Registry");

        this.repositorio = repositorio;

        configurarTema();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1100, 850);
        setMinimumSize(new Dimension(800, 600));
        setLocationRelativeTo(null);

        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(FUNDO);

        raiz.add(criarMenu(), BorderLayout.WEST);

        conteudo.setBackground(FUNDO);
        conteudo.add(criarTelaCadastro(), "cadastro");
        conteudo.add(criarTelaConsulta(), "consulta");

        raiz.add(conteudo, BorderLayout.CENTER);

        setContentPane(raiz);

        tipo.addActionListener(e -> montarCamposEspecificos());

        montarCamposEspecificos();
        mostrarTela("cadastro");
    }

    private void configurarTema() {

        UIManager.put("Panel.background", FUNDO);
        UIManager.put("Label.foreground", TEXTO);
        UIManager.put("TextField.background", CAMPO);
        UIManager.put("TextField.foreground", TEXTO);
        UIManager.put("TextField.caretForeground", DOURADO);

        UIManager.put("ComboBox.background", CAMPO);
        UIManager.put("ComboBox.foreground", TEXTO);
        UIManager.put("ComboBox.selectionBackground", PAINEL);
        UIManager.put("ComboBox.selectionForeground", DOURADO);

        UIManager.put("CheckBox.background", PAINEL);
        UIManager.put("CheckBox.foreground", TEXTO);

        UIManager.put("Button.background", PAINEL);
        UIManager.put("Button.foreground", TEXTO);

        UIManager.put("OptionPane.background", PAINEL);
        UIManager.put("OptionPane.messageForeground", TEXTO);

        UIManager.put("ScrollBar.background", FUNDO);
        UIManager.put("ScrollBar.thumb", BORDA);
    }

    private JPanel criarMenu() {

        JPanel menu = new JPanel();
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBackground(LATERAL);
        menu.setPreferredSize(new Dimension(230, 0));
        menu.setBorder(new EmptyBorder(35, 18, 25, 18));

        JLabel simbolo = new JLabel("H");
        simbolo.setFont(new Font("Serif", Font.BOLD, 58));
        simbolo.setForeground(DOURADO);
        simbolo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel marca = new JLabel("HOGWARTS");
        marca.setFont(new Font("Serif", Font.BOLD, 25));
        marca.setForeground(DOURADO);
        marca.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("R E G I S T R Y");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subtitulo.setForeground(SECUNDARIO);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        menu.add(simbolo);
        menu.add(Box.createVerticalStrut(8));
        menu.add(marca);
        menu.add(Box.createVerticalStrut(5));
        menu.add(subtitulo);
        menu.add(Box.createVerticalStrut(45));

        JLabel navegacaoLabel = new JLabel("NAVEGAÇÃO");
        navegacaoLabel.setForeground(SECUNDARIO);
        navegacaoLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        navegacaoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        menu.add(navegacaoLabel);
        menu.add(Box.createVerticalStrut(15));

        menuCadastro = criarBotao("Novo cadastro", false);
        menuConsulta = criarBotao("Consultar registros", false);

        menuCadastro.setMaximumSize(new Dimension(220, 48));
        menuConsulta.setMaximumSize(new Dimension(220, 48));

        menuCadastro.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuConsulta.setAlignmentX(Component.CENTER_ALIGNMENT);

        menuCadastro.addActionListener(e -> mostrarTela("cadastro"));

        menuConsulta.addActionListener(e -> {
            mostrarTela("consulta");
            listar();
        });

        menu.add(menuCadastro);
        menu.add(Box.createVerticalStrut(12));
        menu.add(menuConsulta);

        menu.add(Box.createVerticalGlue());

        JLabel lema = new JLabel(
                "<html><center>Draco dormiens<br>"
                        + "nunquam titillandus</center></html>"
        );

        lema.setForeground(SECUNDARIO);
        lema.setFont(new Font("Serif", Font.ITALIC, 15));
        lema.setAlignmentX(Component.CENTER_ALIGNMENT);

        menu.add(lema);
        menu.add(Box.createVerticalStrut(25));

        JLabel rodape = new JLabel("MINISTÉRIO DA MAGIA");
        rodape.setForeground(DOURADO);
        rodape.setFont(new Font("SansSerif", Font.PLAIN, 10));
        rodape.setAlignmentX(Component.CENTER_ALIGNMENT);

        menu.add(rodape);

        return menu;
    }

    private JPanel criarTelaCadastro() {

        JPanel tela = new JPanel(new BorderLayout());
        tela.setBackground(FUNDO);
        tela.setBorder(new EmptyBorder(25, 30, 25, 30));

        tela.add(
                criarCabecalho(
                        "MINISTÉRIO DA MAGIA / REGISTROS",
                        "Registro de personagem",
                        "Adicione um novo integrante do mundo bruxo."
                ),
                BorderLayout.NORTH
        );

        JPanel formulario = new JPanel();
        formulario.setLayout(new BoxLayout(
                formulario, BoxLayout.Y_AXIS
        ));
        formulario.setBackground(FUNDO);

        JPanel pessoais = criarPainel();

        pessoais.add(criarTituloSecao(
                "01. Informações pessoais"
        ));

        pessoais.add(Box.createVerticalStrut(18));

        JPanel categoria = new JPanel(new GridLayout(1, 1));
        categoria.setBackground(PAINEL);

        estilizarCampo(tipo);

        categoria.add(criarGrupoCampo("Categoria", tipo));

        pessoais.add(categoria);
        pessoais.add(Box.createVerticalStrut(14));

        JPanel nome = new JPanel(new GridLayout(1, 1));
        nome.setBackground(PAINEL);

        nome.add(criarCampoTexto("Nome"));

        pessoais.add(nome);
        pessoais.add(Box.createVerticalStrut(14));

        JPanel dados = criarGrade();

        dados.add(criarCampoTexto("Idade"));
        dados.add(criarCampoTexto("Gênero"));

        pessoais.add(dados);

        formulario.add(pessoais);
        formulario.add(Box.createVerticalStrut(18));

        JPanel especificos = criarPainel();

        tituloEspecifico.setForeground(DOURADO);
        tituloEspecifico.setFont(new Font(
                "Serif", Font.BOLD, 22
        ));

        tituloEspecifico.setAlignmentX(Component.LEFT_ALIGNMENT);

        especificos.add(tituloEspecifico);
        especificos.add(Box.createVerticalStrut(18));

        camposEspecificos.setLayout(new GridLayout(0, 2, 18, 16));
        camposEspecificos.setBackground(PAINEL);

        especificos.add(camposEspecificos);

        formulario.add(especificos);
        formulario.add(Box.createVerticalStrut(18));

        JPanel acoes = new JPanel(new FlowLayout(
                FlowLayout.RIGHT, 12, 5
        ));

        acoes.setBackground(FUNDO);

        JButton limpar = criarBotao("Limpar formulário", false);
        JButton cadastrar = criarBotao("Cadastrar personagem", true);

        limpar.addActionListener(e -> limparCampos());
        cadastrar.addActionListener(e -> cadastrar());

        acoes.add(limpar);
        acoes.add(cadastrar);

        formulario.add(acoes);
        formulario.add(Box.createVerticalGlue());

        JScrollPane scroll = criarScroll(formulario);

        tela.add(scroll, BorderLayout.CENTER);

        return tela;
    }

    private JPanel criarTelaConsulta() {

        JPanel tela = new JPanel(new BorderLayout(0, 20));
        tela.setBackground(FUNDO);
        tela.setBorder(new EmptyBorder(25, 30, 25, 30));

        tela.add(
                criarCabecalho(
                        "MINISTÉRIO DA MAGIA / ARQUIVO",
                        "Personagens cadastrados",
                        "Consulte os registros armazenados no banco de dados."
                ),
                BorderLayout.NORTH
        );

        JPanel painel = new JPanel(new BorderLayout(0, 18));
        painel.setBackground(PAINEL);

        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDA),
                new EmptyBorder(20, 20, 20, 20)
        ));

        painel.add(
                criarTituloSecao("Arquivo de Hogwarts"),
                BorderLayout.NORTH
        );

        resultado.setEditable(false);
        resultado.setLineWrap(true);
        resultado.setWrapStyleWord(true);

        resultado.setBackground(CAMPO);
        resultado.setForeground(TEXTO);
        resultado.setFont(new Font(
                "SansSerif", Font.PLAIN, 15
        ));

        resultado.setBorder(new EmptyBorder(20, 20, 20, 20));

        painel.add(criarScroll(resultado), BorderLayout.CENTER);

        tela.add(painel, BorderLayout.CENTER);

        JPanel acoes = new JPanel(new FlowLayout(
                FlowLayout.RIGHT, 12, 0
        ));

        acoes.setBackground(FUNDO);

        JButton voltar = criarBotao("Novo cadastro", false);
        JButton atualizar = criarBotao("Atualizar registros", true);

        voltar.addActionListener(e -> mostrarTela("cadastro"));
        atualizar.addActionListener(e -> listar());

        acoes.add(voltar);
        acoes.add(atualizar);

        tela.add(acoes, BorderLayout.SOUTH);

        return tela;
    }

    private JPanel criarCabecalho(
            String categoria,
            String titulo,
            String descricao
    ) {

        JPanel cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(
                cabecalho, BoxLayout.Y_AXIS
        ));

        cabecalho.setBackground(FUNDO);
        cabecalho.setBorder(new EmptyBorder(0, 0, 25, 0));

        JLabel etiqueta = new JLabel(categoria);
        etiqueta.setForeground(DOURADO);
        etiqueta.setFont(new Font(
                "SansSerif", Font.BOLD, 11
        ));

        JLabel principal = new JLabel(titulo);
        principal.setForeground(TEXTO);
        principal.setFont(new Font(
                "Serif", Font.BOLD, 34
        ));

        JLabel detalhe = new JLabel(descricao);
        detalhe.setForeground(SECUNDARIO);
        detalhe.setFont(new Font(
                "SansSerif", Font.PLAIN, 14
        ));

        cabecalho.add(etiqueta);
        cabecalho.add(Box.createVerticalStrut(8));
        cabecalho.add(principal);
        cabecalho.add(Box.createVerticalStrut(8));
        cabecalho.add(detalhe);

        return cabecalho;
    }

    private JPanel criarPainel() {

        JPanel painel = new JPanel();

        painel.setLayout(new BoxLayout(
                painel, BoxLayout.Y_AXIS
        ));

        painel.setBackground(PAINEL);

        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDA),
                new EmptyBorder(22, 22, 22, 22)
        ));

        painel.setAlignmentX(Component.LEFT_ALIGNMENT);

        return painel;
    }

    private JPanel criarGrade() {

        JPanel grade = new JPanel(
                new GridLayout(0, 2, 18, 16)
        );

        grade.setBackground(PAINEL);

        return grade;
    }

    private JLabel criarTituloSecao(String texto) {

        JLabel titulo = new JLabel(texto);

        titulo.setForeground(DOURADO);
        titulo.setFont(new Font("Serif", Font.BOLD, 22));
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        return titulo;
    }

    private JPanel criarGrupoCampo(
            String nome,
            JComponent componente
    ) {

        JPanel grupo = new JPanel(new BorderLayout(0, 7));
        grupo.setBackground(PAINEL);

        JLabel label = new JLabel(nome);
        label.setForeground(TEXTO);
        label.setFont(new Font(
                "SansSerif", Font.PLAIN, 13
        ));

        grupo.add(label, BorderLayout.NORTH);
        grupo.add(componente, BorderLayout.CENTER);

        return grupo;
    }

    private JPanel criarCampoTexto(String nome) {

        return criarCampo(nome, new JTextField());
    }

    private JPanel criarCampo(
            String nome,
            JComponent componente
    ) {

        estilizarCampo(componente);

        entradas.put(nome, componente);

        return criarGrupoCampo(nome, componente);
    }

    private void estilizarCampo(JComponent componente) {

        componente.setBackground(CAMPO);
        componente.setForeground(TEXTO);
        componente.setFont(new Font(
                "SansSerif", Font.PLAIN, 14
        ));

        componente.setPreferredSize(new Dimension(180, 42));
        componente.setMinimumSize(new Dimension(100, 42));

        componente.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDA),
                new EmptyBorder(5, 10, 5, 10)
        ));

        if (componente instanceof JTextField texto) {
            texto.setCaretColor(DOURADO);
            texto.setSelectionColor(BORDA);
            texto.setSelectedTextColor(TEXTO);
        }

        if (componente instanceof JCheckBox check) {
            check.setBackground(PAINEL);
            check.setForeground(TEXTO);
            check.setFocusPainted(false);
        }

        if (componente instanceof JComboBox<?> combo) {

            combo.setRenderer(new DefaultListCellRenderer() {

                @Override
                public Component getListCellRendererComponent(
                        JList<?> list,
                        Object value,
                        int index,
                        boolean isSelected,
                        boolean cellHasFocus
                ) {

                    JLabel label = (JLabel)
                            super.getListCellRendererComponent(
                                    list,
                                    value,
                                    index,
                                    isSelected,
                                    cellHasFocus
                            );

                    label.setBackground(
                            isSelected ? BORDA : CAMPO
                    );

                    label.setForeground(
                            isSelected ? DOURADO : TEXTO
                    );

                    label.setBorder(
                            new EmptyBorder(7, 10, 7, 10)
                    );

                    return label;
                }
            });
        }

        if (componente instanceof JSpinner spinner) {

            JSpinner.DefaultEditor editor =
                    (JSpinner.DefaultEditor) spinner.getEditor();

            JFormattedTextField texto = editor.getTextField();

            texto.setBackground(CAMPO);
            texto.setForeground(TEXTO);
            texto.setCaretColor(DOURADO);
            texto.setFont(new Font(
                    "SansSerif", Font.PLAIN, 14
            ));
        }
    }

    private JButton criarBotao(
            String texto,
            boolean principal
    ) {

        JButton botao = new JButton(texto);

        Color normal = principal ? DOURADO : PAINEL;

        Color hover = principal
                ? Color.decode("#E9CB90")
                : Color.decode("#34483C");

        botao.setBackground(normal);
        botao.setForeground(principal ? LATERAL : TEXTO);

        botao.setFont(new Font(
                "SansSerif", Font.BOLD, 13
        ));

        botao.setFocusPainted(false);
        botao.setOpaque(true);
        botao.setContentAreaFilled(true);

        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        principal ? DOURADO : BORDA
                ),
                new EmptyBorder(12, 18, 12, 18)
        ));

        botao.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                botao.setBackground(hover);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                botao.setBackground(normal);
            }
        });

        return botao;
    }

    private JScrollPane criarScroll(Component componente) {

        JScrollPane scroll = new JScrollPane(componente);

        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(FUNDO);

        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scroll.getVerticalScrollBar().setUnitIncrement(18);

        return scroll;
    }

    private void mostrarTela(String tela) {

        navegacao.show(conteudo, tela);

        menuCadastro.setForeground(
                tela.equals("cadastro") ? DOURADO : TEXTO
        );

        menuConsulta.setForeground(
                tela.equals("consulta") ? DOURADO : TEXTO
        );
    }

    private void montarCamposEspecificos() {

        camposEspecificos.removeAll();

        entradas.keySet().removeIf(nome ->
                !nome.equals("Nome")
                        && !nome.equals("Idade")
                        && !nome.equals("Gênero")
        );

        String categoria = (String) tipo.getSelectedItem();

        if ("Trouxa".equals(categoria)) {

            tituloEspecifico.setText(
                    "02. Informações não mágicas"
            );

            camposEspecificos.add(
                    criarCampoTexto("Profissão")
            );

            camposEspecificos.add(
                    criarCampoTexto("Hobbie")
            );

            camposEspecificos.add(
                    criarCampo(
                            "Ceticismo",
                            new JSpinner(
                                    new SpinnerNumberModel(1, 1, 10, 1)
                            )
                    )
            );

            camposEspecificos.add(
                    criarCampo(
                            "Sabe sobre magia",
                            new JCheckBox("Possui conhecimento")
                    )
            );

        } else {

            tituloEspecifico.setText(
                    "02. Identidade mágica"
            );

            camposEspecificos.add(
                    criarCampoTexto("Patrono")
            );

            camposEspecificos.add(
                    criarCampo(
                            "Casa",
                            new JComboBox<>(Casa.values())
                    )
            );

            camposEspecificos.add(
                    criarCampoTexto("Núcleo da varinha")
            );

            camposEspecificos.add(
                    criarCampo(
                            "Sangue",
                            new JComboBox<>(Sangue.values())
                    )
            );

            camposEspecificos.add(
                    criarCampoTexto("Pet")
            );

            camposEspecificos.add(
                    criarCampoTexto("Bicho-papão")
            );

            switch (categoria) {

                case "Aluno" -> camposEspecificos.add(
                        criarCampo(
                                "Ano escolar",
                                new JSpinner(
                                        new SpinnerNumberModel(1, 1, 7, 1)
                                )
                        )
                );

                case "Professor" -> camposEspecificos.add(
                        criarCampoTexto("Disciplina")
                );

                case "Funcionario" -> camposEspecificos.add(
                        criarCampoTexto("Cargo")
                );
            }

            camposEspecificos.add(
                    criarCampo(
                            "Comensal da Morte",
                            new JCheckBox("Sim")
                    )
            );
        }

        camposEspecificos.revalidate();
        camposEspecificos.repaint();
    }

    private String valor(String nome) {

        return ((JTextField) entradas.get(nome))
                .getText().trim();
    }

    private boolean marcado(String nome) {

        return ((JCheckBox) entradas.get(nome))
                .isSelected();
    }

    private int numero(String nome) throws java.text.ParseException {

        JSpinner spinner = (JSpinner) entradas.get(nome);

        spinner.commitEdit();

        return (Integer) spinner.getValue();
    }

    private void limparCampos() {

        for (JComponent componente : entradas.values()) {

            if (componente instanceof JTextField texto) {
                texto.setText("");

            } else if (componente instanceof JCheckBox check) {
                check.setSelected(false);

            } else if (componente instanceof JComboBox<?> combo) {
                combo.setSelectedIndex(0);

            } else if (componente instanceof JSpinner spinner) {
                spinner.setValue(1);
            }
        }
    }

    private void cadastrar() {

        try {

            String nome = valor("Nome");
            String genero = valor("Gênero");

            if (nome.isBlank() || genero.isBlank()) {

                throw new IllegalArgumentException(
                        "Preencha o nome e o gênero."
                );
            }

            int idade = Integer.parseInt(valor("Idade"));

            if (idade < 0) {

                throw new IllegalArgumentException(
                        "A idade não pode ser negativa."
                );
            }

            String categoria = (String) tipo.getSelectedItem();

            Pessoa pessoa;

            if ("Trouxa".equals(categoria)) {

                pessoa = new Trouxa(
                        nome,
                        idade,
                        genero,
                        valor("Profissão"),
                        marcado("Sabe sobre magia"),
                        valor("Hobbie"),
                        numero("Ceticismo")
                );

            } else {

                String patrono = valor("Patrono");
                String nucleo = valor("Núcleo da varinha");
                String pet = valor("Pet");
                String bicho = valor("Bicho-papão");

                Casa casa = (Casa) ((JComboBox<?>)
                        entradas.get("Casa")).getSelectedItem();

                Sangue sangue = (Sangue) ((JComboBox<?>)
                        entradas.get("Sangue")).getSelectedItem();

                boolean comensal = marcado("Comensal da Morte");

                pessoa = switch (categoria) {

                    case "Aluno" -> new Aluno(
                            nome,
                            idade,
                            genero,
                            patrono,
                            casa,
                            nucleo,
                            sangue,
                            pet,
                            bicho,
                            comensal,
                            numero("Ano escolar")
                    );

                    case "Professor" -> new Professor(
                            nome,
                            idade,
                            genero,
                            patrono,
                            casa,
                            nucleo,
                            sangue,
                            pet,
                            bicho,
                            comensal,
                            valor("Disciplina")
                    );

                    case "Funcionario" -> new Funcionario(
                            nome,
                            idade,
                            genero,
                            patrono,
                            casa,
                            nucleo,
                            sangue,
                            pet,
                            bicho,
                            comensal,
                            valor("Cargo")
                    );

                    default -> throw new IllegalArgumentException(
                            "Categoria inválida."
                    );
                };
            }

            repositorio.cadastrar(pessoa);

            JOptionPane.showMessageDialog(
                    this,
                    nome + " foi registrado com sucesso!",
                    "Cadastro concluído",
                    JOptionPane.INFORMATION_MESSAGE
            );

            limparCampos();

            mostrarTela("consulta");

            listar();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe uma idade válida.",
                    "Dados inválidos",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Erro no cadastro",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void listar() {

        try {

            java.util.List<String> pessoas = repositorio.listar();

            if (pessoas.isEmpty()) {

                resultado.setText(
                        "Nenhum personagem cadastrado até o momento."
                );

                return;
            }

            StringBuilder registros = new StringBuilder();

            int contador = 1;

            for (String pessoa : pessoas) {

                registros.append("REGISTRO ")
                        .append(contador++)
                        .append("\n\n");

                registros.append(
                        pessoa.replace(" | ", "\n").strip()
                );

                registros.append(
                        "\n\n────────────────────────────────\n\n"
                );
            }

            resultado.setText(registros.toString());
            resultado.setCaretPosition(0);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Erro na consulta",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
