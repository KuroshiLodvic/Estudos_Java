package biblioteca;

import javax.swing.*;
import java.awt.*;

/**
 * Interface gráfica para o sistema de biblioteca.
 * Permite cadastrar e pesquisar itens (Livros e TCCs).
 *
 * @author Alexandre
 * @version 1.0
 */
public class TelaBiblioteca extends JFrame {

    // ========== ATRIBUTOS DA TELA ==========
    private Biblioteca biblioteca;

    // Painéis principais
    private JTabbedPane painelAbas;
    private JLabel labelStatus;

    // Componentes do cadastro
    private JComboBox<String> comboTipoItem;
    private JTextField campoCodigo;
    private JTextField campoTitulo;
    private JTextField campoAutor;
    private JTextField campoAno;

    // Campos específicos - Livro
    private JTextField campoIsbn;
    private JTextField campoPaginas;
    private JTextField campoGenero;

    // Campos específicos - TCC
    private JTextField campoCurso;
    private JTextField campoOrientador;
    private JTextField campoArea;

    private JTextArea areaMensagens;
    private JButton botaoCadastrar;
    private JButton botaoLimpar;

    // Componentes da pesquisa
    private JTextField campoPesquisaCodigo;
    private JTextField campoPesquisaTitulo;
    private JTextArea areaResultadoPesquisa;
    private JButton botaoPesquisarCodigo;
    private JButton botaoPesquisarTitulo;
    private JButton botaoListarTodos;
    private JButton botaoListarDisponiveis;
    private JButton botaoEmprestar;
    private JButton botaoDevolver;
    private JButton botaoDetalhes;

    // ========== CONSTRUTOR ==========
    public TelaBiblioteca() {
        biblioteca = new Biblioteca("Biblioteca Universitária");
        configurarTela();
        carregarItensExemplo();
        atualizarStatus();
    }

    // ========== CONFIGURAÇÃO DA TELA ==========
    private void configurarTela() {
        setTitle("📚 Sistema de Biblioteca");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 750);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Painel principal com abas
        painelAbas = new JTabbedPane();
        painelAbas.addTab("📝 Cadastrar Item", criarPainelCadastro());
        painelAbas.addTab("🔍 Pesquisar Itens", criarPainelPesquisa());
        painelAbas.addTab("📊 Todos os Itens", criarPainelLista());

        add(painelAbas, BorderLayout.CENTER);

        // Barra de status
        labelStatus = new JLabel("✅ Sistema pronto para uso");
        labelStatus.setBorder(BorderFactory.createEtchedBorder());
        labelStatus.setFont(new Font("Arial", Font.PLAIN, 12));
        add(labelStatus, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ========== PAINEL DE CADASTRO ==========
    private JPanel criarPainelCadastro() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel de campos
        JPanel painelCampos = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Linha 0: Tipo de item
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("Tipo de Item:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        comboTipoItem = new JComboBox<>(new String[]{"Livro", "TCC"});
        comboTipoItem.addActionListener(e -> atualizarCamposCadastro());
        painelCampos.add(comboTipoItem, gbc);

        // Linha 1: Código
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("Código:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        campoCodigo = new JTextField(15);
        painelCampos.add(campoCodigo, gbc);

        // Linha 2: Título
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("Título:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        campoTitulo = new JTextField(15);
        painelCampos.add(campoTitulo, gbc);

        // Linha 3: Autor
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("Autor:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        campoAutor = new JTextField(15);
        painelCampos.add(campoAutor, gbc);

        // Linha 4: Ano
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("Ano:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        campoAno = new JTextField(15);
        painelCampos.add(campoAno, gbc);

        // ====== CAMPOS ESPECÍFICOS PARA LIVRO ======
        // ISBN
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("ISBN:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        campoIsbn = new JTextField(15);
        painelCampos.add(campoIsbn, gbc);

        // Gênero
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("Gênero:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        campoGenero = new JTextField(15);
        painelCampos.add(campoGenero, gbc);

        // Páginas
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("Páginas:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        campoPaginas = new JTextField(15);
        painelCampos.add(campoPaginas, gbc);

        // ====== CAMPOS ESPECÍFICOS PARA TCC ======
        // Curso
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("Curso:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        campoCurso = new JTextField(15);
        painelCampos.add(campoCurso, gbc);

        // Orientador
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("Orientador:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 9;
        gbc.gridwidth = 2;
        campoOrientador = new JTextField(15);
        painelCampos.add(campoOrientador, gbc);

        // Área
        gbc.gridx = 0;
        gbc.gridy = 10;
        gbc.gridwidth = 1;
        painelCampos.add(new JLabel("Área:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 10;
        gbc.gridwidth = 2;
        campoArea = new JTextField(15);
        painelCampos.add(campoArea, gbc);

        // Botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        botaoCadastrar = new JButton("✅ Cadastrar Item");
        botaoCadastrar.setBackground(new Color(144, 238, 144));
        botaoCadastrar.addActionListener(e -> cadastrarItem());

        botaoLimpar = new JButton("🧹 Limpar Campos");
        botaoLimpar.addActionListener(e -> limparCamposCadastro());

        painelBotoes.add(botaoCadastrar);
        painelBotoes.add(botaoLimpar);

        // Área de mensagens
        areaMensagens = new JTextArea(8, 50);
        areaMensagens.setEditable(false);
        areaMensagens.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollMensagens = new JScrollPane(areaMensagens);
        scrollMensagens.setBorder(BorderFactory.createTitledBorder("📋 Mensagens"));

        // Montagem do painel
        JPanel painelSuperior = new JPanel(new BorderLayout());
        painelSuperior.add(painelCampos, BorderLayout.CENTER);
        painelSuperior.add(painelBotoes, BorderLayout.SOUTH);

        painel.add(painelSuperior, BorderLayout.NORTH);
        painel.add(scrollMensagens, BorderLayout.CENTER);

        // Inicializar visibilidade dos campos
        atualizarCamposCadastro();

        return painel;
    }

    // ========== PAINEL DE PESQUISA ==========
    private JPanel criarPainelPesquisa() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Painel de pesquisa
        JPanel painelPesquisa = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Pesquisar por código
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        painelPesquisa.add(new JLabel("Buscar por Código:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        campoPesquisaCodigo = new JTextField(10);
        painelPesquisa.add(campoPesquisaCodigo, gbc);

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        botaoPesquisarCodigo = new JButton("🔍 Buscar");
        botaoPesquisarCodigo.addActionListener(e -> pesquisarPorCodigo());
        painelPesquisa.add(botaoPesquisarCodigo, gbc);

        // Pesquisar por título
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        painelPesquisa.add(new JLabel("Buscar por Título:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        campoPesquisaTitulo = new JTextField(10);
        painelPesquisa.add(campoPesquisaTitulo, gbc);

        gbc.gridx = 2;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        botaoPesquisarTitulo = new JButton("🔍 Buscar");
        botaoPesquisarTitulo.addActionListener(e -> pesquisarPorTitulo());
        painelPesquisa.add(botaoPesquisarTitulo, gbc);

        // Botões de ação
        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        botaoListarTodos = new JButton("📚 Listar Todos");
        botaoListarTodos.addActionListener(e -> listarTodosItens());

        botaoListarDisponiveis = new JButton("✅ Listar Disponíveis");
        botaoListarDisponiveis.addActionListener(e -> listarItensDisponiveis());

        botaoEmprestar = new JButton("📤 Emprestar");
        botaoEmprestar.addActionListener(e -> emprestarItem());

        botaoDevolver = new JButton("📥 Devolver");
        botaoDevolver.addActionListener(e -> devolverItem());

        botaoDetalhes = new JButton("📋 Ver Detalhes");
        botaoDetalhes.addActionListener(e -> verDetalhesItem());

        painelAcoes.add(botaoListarTodos);
        painelAcoes.add(botaoListarDisponiveis);
        painelAcoes.add(botaoEmprestar);
        painelAcoes.add(botaoDevolver);
        painelAcoes.add(botaoDetalhes);

        // Área de resultados
        areaResultadoPesquisa = new JTextArea(20, 50);
        areaResultadoPesquisa.setEditable(false);
        areaResultadoPesquisa.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollResultados = new JScrollPane(areaResultadoPesquisa);
        scrollResultados.setBorder(BorderFactory.createTitledBorder("📋 Resultados"));

        // Montagem
        JPanel painelSuperior = new JPanel(new BorderLayout());
        painelSuperior.add(painelPesquisa, BorderLayout.NORTH);
        painelSuperior.add(painelAcoes, BorderLayout.SOUTH);

        painel.add(painelSuperior, BorderLayout.NORTH);
        painel.add(scrollResultados, BorderLayout.CENTER);

        return painel;
    }

    // ========== PAINEL DE LISTA ==========
    private JPanel criarPainelLista() {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextArea areaLista = new JTextArea(30, 60);
        areaLista.setEditable(false);
        areaLista.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(areaLista);
        scroll.setBorder(BorderFactory.createTitledBorder("📚 Todos os Itens"));

        JButton botaoAtualizar = new JButton("🔄 Atualizar Lista");
        botaoAtualizar.addActionListener(e -> {
            areaLista.setText("");
            for (int i = 0; i < biblioteca.contador; i++) {
                areaLista.append(biblioteca.itens[i].exibirDetalhes() + "\n\n");
            }
            if (biblioteca.contador == 0) {
                areaLista.setText("📭 Nenhum item cadastrado.");
            }
            atualizarStatus();
        });

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelBotoes.add(botaoAtualizar);

        painel.add(scroll, BorderLayout.CENTER);
        painel.add(painelBotoes, BorderLayout.SOUTH);

        // Atualizar automaticamente ao abrir a aba
        painel.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & java.awt.event.HierarchyEvent.DISPLAYABILITY_CHANGED) != 0) {
                if (painel.isDisplayable()) {
                    areaLista.setText("");
                    for (int i = 0; i < biblioteca.contador; i++) {
                        areaLista.append(biblioteca.itens[i].exibirDetalhes() + "\n\n");
                    }
                    if (biblioteca.contador == 0) {
                        areaLista.setText("📭 Nenhum item cadastrado.");
                    }
                    atualizarStatus();
                }
            }
        });

        return painel;
    }

    // ========== MÉTODOS DE CONTROLE ==========

    private void atualizarCamposCadastro() {
        String tipo = (String) comboTipoItem.getSelectedItem();

        // Ocultar todos os campos específicos
        campoIsbn.setVisible(false);
        campoPaginas.setVisible(false);
        campoGenero.setVisible(false);
        campoCurso.setVisible(false);
        campoOrientador.setVisible(false);
        campoArea.setVisible(false);

        // Mostrar campos conforme o tipo
        if (tipo.equals("Livro")) {
            campoIsbn.setVisible(true);
            campoGenero.setVisible(true);
            campoPaginas.setVisible(true);
        } else if (tipo.equals("TCC")) {
            campoCurso.setVisible(true);
            campoOrientador.setVisible(true);
            campoArea.setVisible(true);
        }

        painelAbas.revalidate();
        painelAbas.repaint();
    }

    private void limparCamposCadastro() {
        campoCodigo.setText("");
        campoTitulo.setText("");
        campoAutor.setText("");
        campoAno.setText("");
        campoIsbn.setText("");
        campoPaginas.setText("");
        campoGenero.setText("");
        campoCurso.setText("");
        campoOrientador.setText("");
        campoArea.setText("");
        areaMensagens.setText("");
    }

    private void cadastrarItem() {
        try {
            String tipo = (String) comboTipoItem.getSelectedItem();
            int codigo = Integer.parseInt(campoCodigo.getText());
            String titulo = campoTitulo.getText();
            String autor = campoAutor.getText();
            int ano = Integer.parseInt(campoAno.getText());

            // Verificar se o código já existe
            if (biblioteca.buscarItemPorCodigo(codigo) != null) {
                areaMensagens.append("❌ ERRO: Já existe um item com o código " + codigo + "!\n");
                return;
            }

            // Validar campos obrigatórios
            if (titulo.isEmpty() || autor.isEmpty()) {
                areaMensagens.append("❌ ERRO: Título e Autor são obrigatórios!\n");
                return;
            }

            ItemBiblioteca novoItem = null;

            if (tipo.equals("Livro")) {
                String isbn = campoIsbn.getText();
                String genero = campoGenero.getText();
                int paginas = Integer.parseInt(campoPaginas.getText());
                novoItem = new Livro(titulo, autor, ano, codigo, isbn, paginas, genero);
            } else if (tipo.equals("TCC")) {
                String curso = campoCurso.getText();
                String orientador = campoOrientador.getText();
                String area = campoArea.getText();
                novoItem = new TCC(titulo, autor, ano, codigo, curso, orientador, area);
            }

            if (novoItem != null) {
                String resultado = biblioteca.adicionarItem(novoItem);
                areaMensagens.append(resultado + "\n");
                areaMensagens.append("   " + novoItem.exibirDetalhes() + "\n\n");
                limparCamposCadastro();
                atualizarStatus();
            }

        } catch (NumberFormatException e) {
            areaMensagens.append("❌ ERRO: Verifique os campos numéricos (Código, Ano, Páginas)!\n");
        } catch (Exception e) {
            areaMensagens.append("❌ ERRO: " + e.getMessage() + "\n");
        }
    }

    private void pesquisarPorCodigo() {
        try {
            int codigo = Integer.parseInt(campoPesquisaCodigo.getText());
            ItemBiblioteca item = biblioteca.buscarItemPorCodigo(codigo);

            areaResultadoPesquisa.setText("");
            if (item != null) {
                areaResultadoPesquisa.append("✅ ITEM ENCONTRADO:\n\n");
                areaResultadoPesquisa.append(item.exibirDetalhes());
            } else {
                areaResultadoPesquisa.append("❌ Item com código " + codigo + " não encontrado!");
            }
        } catch (NumberFormatException e) {
            areaResultadoPesquisa.setText("❌ ERRO: Digite um código válido!");
        }
    }

    private void pesquisarPorTitulo() {
        String titulo = campoPesquisaTitulo.getText().trim();
        areaResultadoPesquisa.setText("");

        if (titulo.isEmpty()) {
            areaResultadoPesquisa.setText("❌ Digite um título para buscar!");
            return;
        }

        ItemBiblioteca[] resultados = biblioteca.buscarItemPorTitulo(titulo);

        if (resultados.length > 0) {
            areaResultadoPesquisa.append("🔍 RESULTADOS DA BUSCA POR: \"" + titulo + "\"\n\n");
            for (ItemBiblioteca item : resultados) {
                areaResultadoPesquisa.append("📌 " + item.toString() + "\n");
            }
        } else {
            areaResultadoPesquisa.append("❌ Nenhum item encontrado com o título: \"" + titulo + "\"");
        }
    }

    private void listarTodosItens() {
        areaResultadoPesquisa.setText(biblioteca.listarTodosItens());
    }

    private void listarItensDisponiveis() {
        areaResultadoPesquisa.setText(biblioteca.listarItensDisponiveis());
    }

    private void emprestarItem() {
        String codigoStr = JOptionPane.showInputDialog(this,
            "Digite o código do item para emprestar:");

        if (codigoStr != null && !codigoStr.isEmpty()) {
            try {
                int codigo = Integer.parseInt(codigoStr);
                String resultado = biblioteca.emprestarItem(codigo);
                areaResultadoPesquisa.setText("📤 OPERAÇÃO DE EMPRÉSTIMO:\n\n" + resultado);
                atualizarStatus();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Digite um código válido!");
            }
        }
    }

    private void devolverItem() {
        String codigoStr = JOptionPane.showInputDialog(this,
            "Digite o código do item para devolver:");

        if (codigoStr != null && !codigoStr.isEmpty()) {
            try {
                int codigo = Integer.parseInt(codigoStr);
                String resultado = biblioteca.devolverItem(codigo);
                areaResultadoPesquisa.setText("📥 OPERAÇÃO DE DEVOLUÇÃO:\n\n" + resultado);
                atualizarStatus();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Digite um código válido!");
            }
        }
    }

    private void verDetalhesItem() {
        String codigoStr = JOptionPane.showInputDialog(this,
            "Digite o código do item para ver detalhes:");

        if (codigoStr != null && !codigoStr.isEmpty()) {
            try {
                int codigo = Integer.parseInt(codigoStr);
                String resultado = biblioteca.exibirDetalhesItem(codigo);
                areaResultadoPesquisa.setText("📋 DETALHES DO ITEM:\n\n" + resultado);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Digite um código válido!");
            }
        }
    }

    private void atualizarStatus() {
        int total = biblioteca.contador;
        labelStatus.setText("✅ Sistema pronto para uso | Itens cadastrados: " + total);
    }

    private void carregarItensExemplo() {
        // Livros
        Livro livro1 = new Livro(
            "O Senhor dos Anéis",
            "J.R.R. Tolkien",
            1954,
            1001,
            "978-85-325-2865-0",
            1216,
            "Fantasia"
        );

        Livro livro2 = new Livro(
            "Programação em Java",
            "Cay S. Horstmann",
            2019,
            1002,
            "978-85-7522-511-0",
            1088,
            "Técnico"
        );

        Livro livro3 = new Livro(
            "1984",
            "George Orwell",
            1949,
            1003,
            "978-85-254-1882-7",
            328,
            "Ficção"
        );

        // TCCs
        TCC tcc1 = new TCC(
            "Sistema de Recomendação para Bibliotecas",
            "Maria Santos",
            2024,
            2001,
            "Ciência da Computação",
            "Prof. Dr. Carlos Silva",
            "Inteligência Artificial"
        );

        TCC tcc2 = new TCC(
            "Aplicativo de Controle Financeiro",
            "João Pereira",
            2023,
            2002,
            "Engenharia de Software",
            "Profa. Dra. Ana Souza",
            "Desenvolvimento Mobile"
        );

        biblioteca.adicionarItem(livro1);
        biblioteca.adicionarItem(livro2);
        biblioteca.adicionarItem(livro3);
        biblioteca.adicionarItem(tcc1);
        biblioteca.adicionarItem(tcc2);
    }

    // ========== MAIN ==========
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaBiblioteca());
    }
}