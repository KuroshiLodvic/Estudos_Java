package lab06;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import lab06.exception.CampoVazioException;
import lab06.exception.NotaInvalidaException;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TelaDiscente extends JFrame {

	// ========== ATRIBUTOS ==========
	private ArrayList<Discente> listaDiscentes;

	// Componentes do formulário
	private JTextField campoNome;
	private JTextField campoMatricula;
	private JTextField campoNota1;
	private JTextField campoNota2;
	private JButton botaoCadastrar;
	private JButton botaoLimpar;

	// Componentes da lista
	private JTable tabelaDiscentes;
	private DefaultTableModel modeloTabela;

	// Rótulo de status
	private JLabel labelStatus;

	// ========== CONSTRUTOR ==========
	public TelaDiscente() {
		listaDiscentes = new ArrayList<>();
		configurarTela();
	}

	// ========== CONFIGURAÇÃO DA TELA ==========
	private void configurarTela() {
		setTitle("🎓 Cadastro de Discentes");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(750, 600);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout(10, 10));

		// Painel principal com margem
		JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
		painelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		// Adiciona os painéis
		painelPrincipal.add(criarPainelFormulario(), BorderLayout.NORTH);
		painelPrincipal.add(criarPainelTabela(), BorderLayout.CENTER);

		add(painelPrincipal, BorderLayout.CENTER);

		// Barra de status
		labelStatus = new JLabel("✅ Sistema pronto | Total de discentes: 0");
		labelStatus.setBorder(BorderFactory.createEtchedBorder());
		labelStatus.setFont(new Font("Arial", Font.PLAIN, 12));
		add(labelStatus, BorderLayout.SOUTH);

		setVisible(true);
	}

	// ========== PAINEL DO FORMULÁRIO ==========
	private JPanel criarPainelFormulario() {
		JPanel painel = new JPanel(new BorderLayout(10, 10));
		painel.setBorder(BorderFactory.createTitledBorder("📝 Dados do Discente"));

		// Painel de campos
		JPanel painelCampos = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(5, 5, 5, 5);
		gbc.fill = GridBagConstraints.HORIZONTAL;

		// Linha 0: Nome
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridwidth = 1;
		painelCampos.add(new JLabel("Nome:"), gbc);

		gbc.gridx = 1;
		gbc.gridy = 0;
		gbc.gridwidth = 3;
		campoNome = new JTextField(25);
		painelCampos.add(campoNome, gbc);

		// Linha 1: Matrícula
		gbc.gridx = 0;
		gbc.gridy = 1;
		gbc.gridwidth = 1;
		painelCampos.add(new JLabel("Matrícula:"), gbc);

		gbc.gridx = 1;
		gbc.gridy = 1;
		gbc.gridwidth = 3;
		campoMatricula = new JTextField(25);
		painelCampos.add(campoMatricula, gbc);

		// Linha 2: Nota 1
		gbc.gridx = 0;
		gbc.gridy = 2;
		gbc.gridwidth = 1;
		painelCampos.add(new JLabel("Nota 1:"), gbc);

		gbc.gridx = 1;
		gbc.gridy = 2;
		gbc.gridwidth = 1;
		campoNota1 = new JTextField(10);
		painelCampos.add(campoNota1, gbc);

		// Linha 2: Nota 2
		gbc.gridx = 2;
		gbc.gridy = 2;
		gbc.gridwidth = 1;
		painelCampos.add(new JLabel("Nota 2:"), gbc);

		gbc.gridx = 3;
		gbc.gridy = 2;
		gbc.gridwidth = 1;
		campoNota2 = new JTextField(10);
		painelCampos.add(campoNota2, gbc);

		// Painel de botões
		JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

		botaoCadastrar = new JButton("✅ Cadastrar");
		botaoCadastrar.setBackground(new Color(144, 238, 144));
		botaoCadastrar.setFont(new Font("Arial", Font.BOLD, 12));
		botaoCadastrar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				cadastrarDiscente();
			}
		});

		botaoLimpar = new JButton("🧹 Limpar");
		botaoLimpar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				limparCampos();
			}
		});

		painelBotoes.add(botaoCadastrar);
		painelBotoes.add(botaoLimpar);

		painel.add(painelCampos, BorderLayout.CENTER);
		painel.add(painelBotoes, BorderLayout.SOUTH);

		return painel;
	}

	// ========== PAINEL DA TABELA ==========
	private JPanel criarPainelTabela() {
		JPanel painel = new JPanel(new BorderLayout(10, 10));
		painel.setBorder(BorderFactory.createTitledBorder("📋 Lista de Discentes"));

		// Modelo da tabela (não editável)
		String[] colunas = {"Matrícula", "Nome", "Nota 1", "Nota 2", "Média", "Status"};
		modeloTabela = new DefaultTableModel(colunas, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false; // Impede edição direta na tabela
			}
		};

		tabelaDiscentes = new JTable(modeloTabela);
		tabelaDiscentes.setFont(new Font("Arial", Font.PLAIN, 12));
		tabelaDiscentes.setRowHeight(25);
		tabelaDiscentes.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

		JScrollPane scroll = new JScrollPane(tabelaDiscentes);
		scroll.setPreferredSize(new Dimension(700, 250));

		painel.add(scroll, BorderLayout.CENTER);

		return painel;
	}

	// ========== MÉTODOS DE CONTROLE ==========

	/**
	 * Cadastra um novo discente com base nos dados do formulário.
	 */
	private void cadastrarDiscente() {
		try {
			// ========== 1. CAPTURAR DADOS DA INTERFACE ==========
			String nome = campoNome.getText().trim();
			String matricula = campoMatricula.getText().trim();
			String nota1Str = campoNota1.getText().trim();
			String nota2Str = campoNota2.getText().trim();

			// ========== 2. VALIDAR CAMPOS ==========
			if (nome.isEmpty()) {
				JOptionPane.showMessageDialog(this,
						"❌ O campo Nome é obrigatório!",
						"Erro de Validação",
						JOptionPane.ERROR_MESSAGE);
				campoNome.requestFocus();
				return;
			}

			if (matricula.isEmpty()) {
				JOptionPane.showMessageDialog(this,
						"❌ O campo Matrícula é obrigatório!",
						"Erro de Validação",
						JOptionPane.ERROR_MESSAGE);
				campoMatricula.requestFocus();
				return;
			}

			if (nota1Str.isEmpty() || nota2Str.isEmpty()) {
				JOptionPane.showMessageDialog(this,
						"❌ As duas notas são obrigatórias!",
						"Erro de Validação",
						JOptionPane.ERROR_MESSAGE);
				return;
			}

			// ========== 3. CONVERTER NOTAS ==========
			float nota1 = Float.parseFloat(nota1Str);
			float nota2 = Float.parseFloat(nota2Str);

			// ========== 4. VALIDAR NOTAS ==========
			if (nota1 < 0 || nota1 > 10) {
				JOptionPane.showMessageDialog(this,
						"❌ A Nota 1 deve estar entre 0 e 10!",
						"Erro de Validação",
						JOptionPane.ERROR_MESSAGE);
				campoNota1.requestFocus();
				return;
			}

			if (nota2 < 0 || nota2 > 10) {
				JOptionPane.showMessageDialog(this,
						"❌ A Nota 2 deve estar entre 0 e 10!",
						"Erro de Validação",
						JOptionPane.ERROR_MESSAGE);
				campoNota2.requestFocus();
				return;
			}

			// ========== 5. VERIFICAR MATRÍCULA DUPLICADA ==========
			for (Discente d : listaDiscentes) {
				if (d.getMatricula().equals(matricula)) {
					JOptionPane.showMessageDialog(this,
							"❌ Já existe um discente com a matrícula " + matricula + "!",
							"Erro de Validação",
							JOptionPane.ERROR_MESSAGE);
					campoMatricula.requestFocus();
					return;
				}
			}

			// ========== 6. CRIAR OBJETO DISCENTE ==========

			Discente novoDiscente = new Discente(nome, matricula);
			novoDiscente.setNota1(nota1);
			novoDiscente.setNota2(nota2);

			// ========== 7. ADICIONAR À LISTA ==========
			listaDiscentes.add(novoDiscente);

			// ========== 8. ADICIONAR À TABELA ==========
			modeloTabela.addRow(new Object[]{
					novoDiscente.getMatricula(),
					novoDiscente.getNome(),
					String.format("%.1f", novoDiscente.getNota1()),
					String.format("%.1f", novoDiscente.getNota2())
					//String.format("%.2f", novoDiscente.calcularMedia()),
					//novoDiscente.getStatus()
			});

			// ========== 9. ATUALIZAR STATUS ==========
			atualizarStatus();

			// ========== 10. MENSAGEM DE SUCESSO ==========
			JOptionPane.showMessageDialog(this,
					"✅ Discente cadastrado com sucesso!\n\n" +
							"Nome: " + nome + "\n" +
							"Matrícula: " + matricula + "\n" +
							"Nota1: " + nota1 + "\n" +
							"Nota2: " + nota2 + "\n",
							//"Média: " + String.format("%.2f", novoDiscente.calcularMedia()) + "\n" +
							//"Status: " + novoDiscente.getStatus(),
							"Sucesso",
							JOptionPane.INFORMATION_MESSAGE);

			// ========== 11. LIMPAR CAMPOS ==========
			limparCampos();

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this,
					"❌ As notas devem ser números válidos!\n" +
							"Exemplo: 7.5 ou 8",
							"Erro de Formato",
							JOptionPane.ERROR_MESSAGE);
		} catch (CampoVazioException cve) {
			JOptionPane.showMessageDialog(null, cve.getMessage());
		} catch (NotaInvalidaException nie) {
			JOptionPane.showMessageDialog(null, nie.getMessage());
		}
	}

	/**
	 * Limpa todos os campos do formulário.
	 */
	private void limparCampos() {
		campoNome.setText("");
		campoMatricula.setText("");
		campoNota1.setText("");
		campoNota2.setText("");
		campoNome.requestFocus();
	}

	/**
	 * Atualiza o rótulo de status com o total de discentes.
	 */
	private void atualizarStatus() {
		labelStatus.setText("✅ Sistema pronto | Total de discentes: " + listaDiscentes.size());
	}

	// ========== MAIN ==========
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new TelaDiscente();
			}
		});
	}
}