package laboratorio04;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import Lab01.Lampada;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Tela gráfica para controle de uma lâmpada.
 */
public class TelaLampada extends JFrame {

    public static final String[] TIPOS_PERMITIDOS = {"LED", "FLUORESCENTE"};
    public static final String[] CORES_PERMITIDAS = {"BRANCA", "AMARELA", "RGB"};

    private SistemaLampada sistema;

    // Componentes da tela
    private JPanel painelLampada;
    private JLabel labelEstado;
    private JLabel labelTipo;
    private JLabel labelCor;
    private JLabel labelInfo;

    // Componentes de controle
    private JButton btnLigar;
    private JButton btnDesligar;
    private JButton btnAlternar;
    private JComboBox<String> comboTipo;
    private JComboBox<String> comboCor;

    /**
     * Construtor da tela.
     */
    public TelaLampada() {
        sistema = new SistemaLampada();
        configurarTela();
        atualizarInterface();
    }

    /**
     * Configura todos os componentes da tela.
     */
    private void configurarTela() {
        setTitle("💡 Controle de Lâmpada");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        setSize(500, 600);
        setLocationRelativeTo(null); // Centraliza na tela

        // ====== PAINEL DE INFORMAÇÕES ======
        JPanel painelInfo = new JPanel(new GridLayout(4, 1, 5, 5));
        painelInfo.setBorder(BorderFactory.createTitledBorder("📋 Informações da Lâmpada"));
        painelInfo.setBackground(new Color(240, 248, 255));

        labelTipo = new JLabel("Tipo: ");
        labelTipo.setFont(new Font("Arial", Font.PLAIN, 14));

        labelCor = new JLabel("Cor: ");
        labelCor.setFont(new Font("Arial", Font.PLAIN, 14));

        labelEstado = new JLabel("Estado: ");
        labelEstado.setFont(new Font("Arial", Font.BOLD, 14));

        labelInfo = new JLabel("Info: ");
        labelInfo.setFont(new Font("Arial", Font.ITALIC, 12));

        painelInfo.add(labelTipo);
        painelInfo.add(labelCor);
        painelInfo.add(labelEstado);
        painelInfo.add(labelInfo);

        // ====== PAINEL DA LÂMPADA ======
        painelLampada = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                desenharLampada(g);
            }
        };
        painelLampada.setBackground(Color.WHITE);
        painelLampada.setPreferredSize(new Dimension(300, 300));
        painelLampada.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // ====== PAINEL DE CONTROLE ======
        JPanel painelControles = new JPanel(new GridBagLayout());
        painelControles.setBorder(BorderFactory.createTitledBorder("🎮 Controles"));
        painelControles.setBackground(new Color(240, 248, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Botão Ligar
        gbc.gridx = 0;
        gbc.gridy = 0;
        btnLigar = new JButton("🟢 Ligar");
        btnLigar.setBackground(new Color(144, 238, 144));
        btnLigar.addActionListener(e -> {
            sistema.ligarLampada();
            atualizarInterface();
        });
        painelControles.add(btnLigar, gbc);

        // Botão Desligar
        gbc.gridx = 1;
        btnDesligar = new JButton("🔴 Desligar");
        btnDesligar.setBackground(new Color(255, 182, 193));
        btnDesligar.addActionListener(e -> {
            sistema.desligarLampada();
            atualizarInterface();
        });
        painelControles.add(btnDesligar, gbc);

        // Botão Alternar
        gbc.gridx = 2;
        btnAlternar = new JButton("🔄 Alternar");
        btnAlternar.setBackground(new Color(173, 216, 230));
        btnAlternar.addActionListener(e -> {
            sistema.alternarEstado();
            atualizarInterface();
        });
        painelControles.add(btnAlternar, gbc);

        // Select Box - Tipo
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        JLabel lblTipo = new JLabel("Tipo:");
        painelControles.add(lblTipo, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        comboTipo = new JComboBox<>(TIPOS_PERMITIDOS);
        comboTipo.addActionListener(e -> {
            String tipoSelecionado = (String) comboTipo.getSelectedItem();
            if (tipoSelecionado != null) {
                sistema.setTipoLampada(tipoSelecionado);
                atualizarInterface();
            }
        });
        painelControles.add(comboTipo, gbc);

        // Select Box - Cor
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        JLabel lblCor = new JLabel("Cor:");
        painelControles.add(lblCor, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        comboCor = new JComboBox<>(CORES_PERMITIDAS);
        comboCor.addActionListener(e -> {
            String corSelecionada = (String) comboCor.getSelectedItem();
            if (corSelecionada != null) {
                sistema.setCorLampada(corSelecionada);
                atualizarInterface();
            }
        });
        painelControles.add(comboCor, gbc);

        // ====== ADICIONAR COMPONENTES À TELA ======
        add(painelInfo, BorderLayout.NORTH);
        add(painelLampada, BorderLayout.CENTER);
        add(painelControles, BorderLayout.SOUTH);

        setVisible(true);
    }

    /**
     * Desenha a lâmpada no painel.
     *
     * @param g Objeto Graphics para desenho
     */
    private void desenharLampada(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON);

        int width = painelLampada.getWidth();
        int height = painelLampada.getHeight();
        int centerX = width / 2;
        int centerY = height / 2 - 20;
        int radius = 80;

        Lampada lampada = sistema.getLampada();

        // ====== DESENHA BRILHO (SE LIGADA) ======
        if (lampada != null && lampada.estado) {
            // Efeito de brilho
            for (int i = 5; i > 0; i--) {
                int alpha = 15 * i;
                g2d.setColor(new Color(255, 255, 100, alpha));
                int expandedRadius = radius + i * 12;
                g2d.fillOval(centerX - expandedRadius, centerY - expandedRadius,
                           expandedRadius * 2, expandedRadius * 2);
            }
        }

        // ====== DEFINE COR DA LÂMPADA ======
        Color corLampada;
        if (lampada != null && lampada.estado) {
            String cor = lampada.cor;
            switch (cor) {
                case "BRANCA":
                    corLampada = new Color(255, 248, 220);
                    break;
                case "AMARELA":
                    corLampada = new Color(255, 215, 0);
                    break;
                case "RGB":
                    // Efeito RGB - gradiente
                    corLampada = new Color(255, 100, 150);
                    break;
                default:
                    corLampada = Color.YELLOW;
            }
        } else {
            corLampada = new Color(200, 200, 200); // Cinza claro (desligada)
        }

        // ====== DESENHA CORPO DA LÂMPADA ======
        g2d.setColor(corLampada);
        g2d.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);

        // ====== DESENHA CONTORNO ======
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);

        // ====== DESENHA BASE DA LÂMPADA ======
        g2d.setColor(new Color(80, 80, 80));
        int baseWidth = 30;
        int baseHeight = 25;
        g2d.fillRect(centerX - baseWidth/2, centerY + radius - 5, baseWidth, baseHeight);
        g2d.setColor(Color.BLACK);
        g2d.drawRect(centerX - baseWidth/2, centerY + radius - 5, baseWidth, baseHeight);

        // ====== DESENHA DETALHES (ROSCA) ======
        g2d.setColor(new Color(120, 120, 120));
        int roscaX = centerX - baseWidth/2 + 3;
        int roscaY = centerY + radius + 5;
        for (int i = 0; i < 3; i++) {
            g2d.drawArc(roscaX, roscaY + i*6, baseWidth - 6, 6, 0, 180);
        }

        // ====== DESENHA TEXTO DO STATUS ======
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        String status;
        if (lampada != null) {
            status = lampada.estado ? "💡 LIGADA" : "⚫ DESLIGADA";
        } else {
            status = "❌ SEM LÂMPADA";
        }

        // Sombra do texto
        g2d.setColor(Color.BLACK);
        g2d.drawString(status, centerX - 40, centerY + radius + 60);
        g2d.setColor(Color.WHITE);
        g2d.drawString(status, centerX - 41, centerY + radius + 59);
        g2d.setColor(Color.BLACK);
        g2d.drawString(status, centerX - 40, centerY + radius + 60);

        // ====== DESENHA TIPO E COR ======
        if (lampada != null) {
            g2d.setFont(new Font("Arial", Font.PLAIN, 12));
            String info = lampada.tipo + " - " + lampada.cor;
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawString(info, centerX - 40, centerY + radius + 80);
        }
    }

    /**
     * Atualiza todos os componentes da interface.
     */
    private void atualizarInterface() {
        Lampada lampada = sistema.getLampada();

        if (lampada != null) {
            labelTipo.setText("Tipo: " + lampada.tipo);
            labelCor.setText("Cor: " + lampada.cor);
            labelEstado.setText("Estado: " + lampada.getEstadoTexto());

            // Muda cor do estado
            if (lampada.estado) {
                labelEstado.setForeground(new Color(0, 150, 0));
            } else {
                labelEstado.setForeground(Color.RED);
            }

            labelInfo.setText("Info: " + lampada.exibirInfo());

            // Sincroniza combos
            comboTipo.setSelectedItem(lampada.tipo);
            comboCor.setSelectedItem(lampada.cor);
        }

        // Redesenha o painel da lâmpada
        painelLampada.repaint();
    }

    /**
     * Método main para executar a tela.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TelaLampada();
        });
    }
}