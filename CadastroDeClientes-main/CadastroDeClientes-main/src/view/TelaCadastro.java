package view;

import java.awt.EventQueue;
import java.awt.Image;
import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import util.Validar;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;

import dao.ClienteDAO;
import dao.DatabaseException;
import model.Cliente;
import model.ClienteTableModel;
import util.DadosMockados;

import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JFormattedTextField;

public class TelaCadastro extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textNome;
	private JTextField textEmail;
	private JTextField textTelefone;
	private JTextField textBuscar;
	private JTable table;
	private ClienteTableModel modelo;
	private ArrayList<Cliente> clientes;
	private FileWriter fileWriter;
	private BufferedWriter bufferedWriter;
	private FileReader fileReader;
	private BufferedReader bufferedReader;
	private ClienteDAO dao = new ClienteDAO();
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaCadastro frame = new TelaCadastro();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public TelaCadastro() {	
		clientes = new ArrayList<>();
		modelo = new ClienteTableModel(clientes);
		
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 737, 658);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		ImageIcon image = new ImageIcon(TelaCadastro.class.getResource("/img/cadastro.png"));
		Image imageScaled = image.getImage();
		Image novaImg = imageScaled.getScaledInstance(80, 80, java.awt.Image.SCALE_SMOOTH);
		lblNewLabel.setIcon(new ImageIcon(novaImg));
		lblNewLabel.setBounds(23, 35, 112, 92);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("CADASTRO DE CLIENTES");
		lblNewLabel_1.setFont(new Font("Dialog", Font.BOLD, 16));
		lblNewLabel_1.setBounds(280, 63, 209, 24);
		contentPane.add(lblNewLabel_1);
		
		JPanel panel = new JPanel();
		panel.setBounds(23, 127, 690, 158);
		contentPane.add(panel);
		panel.setLayout(null);
		
		textNome = new JTextField();
		textNome.setBounds(12, 29, 339, 35);
		panel.add(textNome);
		textNome.setColumns(10);
		
		textEmail = new JTextField();
		textEmail.setBounds(12, 99, 339, 35);
		panel.add(textEmail);
		textEmail.setColumns(10);
		
		textTelefone = new JTextField();
		textTelefone.setBounds(393, 29, 285, 35);
		panel.add(textTelefone);
		textTelefone.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Nome");
		lblNewLabel_2.setBounds(12, 12, 60, 17);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("E-mail");
		lblNewLabel_3.setBounds(12, 80, 60, 17);
		panel.add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("Telefone");
		lblNewLabel_4.setBounds(394, 12, 60, 17);
		panel.add(lblNewLabel_4);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(255, 255, 255));
		panel_2.setBounds(393, 99, 285, 35);
		panel.add(panel_2);
		panel_2.setLayout(null);
		
		JRadioButton rdbtnMasculino = new JRadioButton("Masculino");
		rdbtnMasculino.setBackground(new Color(255, 255, 255));
		rdbtnMasculino.setBounds(0, 8, 130, 25);
		panel_2.add(rdbtnMasculino);
		
		JRadioButton rdbtnFeminino = new JRadioButton("Feminino");
		rdbtnFeminino.setBackground(new Color(255, 255, 255));
		rdbtnFeminino.setBounds(155, 8, 130, 25);
		panel_2.add(rdbtnFeminino);
		
		ButtonGroup buttonGroup = new ButtonGroup();
		buttonGroup.add(rdbtnFeminino);
		buttonGroup.add(rdbtnMasculino);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(23, 299, 690, 81);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JButton btnSalvar = new JButton("Salvar");
		//---------------- SALVAR CLIENTE ----------------------------------
		btnSalvar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				String nome = textNome.getText().toString();
				String email = textEmail.getText().toString();
				String telefone = textTelefone.getText().toString();
				String sexo = rdbtnMasculino.isSelected() ? "Masculino" : "Feminino";
				if (nome.isBlank() || email.isBlank() || telefone.isBlank() 
						|| sexo.isBlank()) {
					JOptionPane.showMessageDialog(TelaCadastro.this, 
							"Preencha todos os campos", "Alerta", 
							JOptionPane.WARNING_MESSAGE);
					return;
				}
				if(!Validar.validarNome(nome)){
					
					JOptionPane.showMessageDialog(TelaCadastro.this, 
							"Nome inválido! Insira apenas letras", "Alerta", 
							JOptionPane.WARNING_MESSAGE);
					return;
				}
				if(!Validar.validarTelefone(telefone)){
					JOptionPane.showMessageDialog(TelaCadastro.this, 
							"Número de telefone inválido! Formato aceito: (99) 99999-9999", "Alerta", 
							JOptionPane.WARNING_MESSAGE);
					return;
				}
				
				if(!Validar.validarEmail(email)){
					JOptionPane.showMessageDialog(TelaCadastro.this, 
							"Email inválido!", "Alerta", 
							JOptionPane.WARNING_MESSAGE);
					return;
				}
	
				Cliente cliente = new Cliente(nome, telefone, email, sexo);
								
				try {
					dao.inserir(cliente);
					modelo.addCliente(cliente);	
					JOptionPane.showMessageDialog(TelaCadastro.this, 
								"Cliente adicionado com sucesso!", "Sucesso!", 
								JOptionPane.INFORMATION_MESSAGE);				
				} catch (DatabaseException e1) {
					JOptionPane.showMessageDialog(TelaCadastro.this, 
							e1.getMessage(), "Alerta", 
							JOptionPane.WARNING_MESSAGE);
				}
	

				textNome.setText("");
				textTelefone.setText("");
				textEmail.setText("");
				buttonGroup.clearSelection();
				
			}
		});
		btnSalvar.setBounds(40, 11, 105, 27);
		panel_1.add(btnSalvar);
		
		//------------- EXCLUIR CLIENTE ----------------------------
		JButton btnExcluir = new JButton("Excluir");
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int indice = table.getSelectedRow();
				if (indice >= 0) {
					Cliente cliente = modelo.getCliente(indice);
					try {
						dao.excluir(cliente.getId());
					} catch (DatabaseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					modelo.removerCliente(indice);
				} else {
					JOptionPane.showMessageDialog(TelaCadastro.this, "Selecione um cliente para excluir!", 
							"Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}
				
			}
		});
		btnExcluir.setBounds(40, 43, 105, 27);
		panel_1.add(btnExcluir);
		
		//----------------- BUSCAR CLIENTE POR NOME --------------------
		JButton btnBuscar = new JButton(" Buscar por nome");
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String buscarNome = textBuscar.getText().toString();
				ArrayList<Cliente> clientes = new ArrayList<>();
				
				if(buscarNome.isBlank()) {
					try {
						modelo.atualizarTabela(dao.listar());
					}catch(DatabaseException e1) {
						JOptionPane.showMessageDialog(TelaCadastro.this, 
								e1.getMessage(), "Alerta", 
								JOptionPane.WARNING_MESSAGE);
					}
				}else {
					try {
						clientes = dao.buscaPorNome(buscarNome);
					} catch (DatabaseException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
					modelo.atualizarTabela(clientes);					
				}
				
				if(clientes.size() == 0) {
					System.out.println("Nenhum cliente encontrado");
				}else {
					System.out.println("Pesquisa: " + buscarNome);
					System.out.println("\nResultados encontrados: " + clientes.size());
					for(Cliente c : clientes) {
						System.out.println(c.getNome());
					}					
				}
			}
		});
		btnBuscar.setBounds(274, 11, 139, 27);
		panel_1.add(btnBuscar);
		
		textBuscar = new JTextField();
		textBuscar.setBounds(423, 11, 257, 27);
		panel_1.add(textBuscar);
		textBuscar.setColumns(10);
		
		MaskFormatter mascara;
		try {
			mascara = new MaskFormatter("##/##/####");
			mascara.setPlaceholderCharacter('_');
		} catch (ParseException e1) {
			e1.printStackTrace();
			mascara = new MaskFormatter();
		}
		
		JFormattedTextField dataInicio = new JFormattedTextField(mascara);
		dataInicio.setBounds(443, 46, 76, 20);
		panel_1.add(dataInicio);
		
		JFormattedTextField dataFim = new JFormattedTextField(mascara);
		dataFim.setBounds(589, 46, 76, 20);
		panel_1.add(dataFim);
		
		JLabel lblNewLabel_5 = new JLabel("Até");
		lblNewLabel_5.setBounds(545, 49, 23, 14);
		panel_1.add(lblNewLabel_5);	
		
		JButton btnBuscarPorPerodo = new JButton("Buscar por período");
		btnBuscarPorPerodo.setBounds(274, 43, 139, 27);
		//----------- BUSCAR CLIENTE POR PERÍODO -------------------
		btnBuscarPorPerodo.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				if(dataInicio.getText().isBlank() || dataFim.getText().isBlank()) {
					JOptionPane.showMessageDialog(TelaCadastro.this, "Informe as duas datas para realizar a consulta", 
							"Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}
				
				try {
					// Tratamento de erros
					SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
					formato.setLenient(false);				
				    Date inicio = formato.parse(dataInicio.getText());
				    Date fim = formato.parse(dataFim.getText());
				    
				    if(inicio.after(fim)) {
						JOptionPane.showMessageDialog(TelaCadastro.this, "A data inicial deve anteceder a data final", 
								"Aviso", JOptionPane.WARNING_MESSAGE);
						return;
				    }
				    
				    try {
				    	// passa a data no formato yyyy-MM-dd para a consulta
				    	SimpleDateFormat formato1 = new SimpleDateFormat("yyyy-MM-dd");
						ArrayList<Cliente> clientes = dao.buscaPorData(formato1.format(inicio), formato1.format(fim));
						modelo.atualizarTabela(clientes);
					} catch (DatabaseException e1) {
						JOptionPane.showMessageDialog(TelaCadastro.this, e1.getMessage(), 
								"Aviso", JOptionPane.WARNING_MESSAGE);
					}
				} catch (ParseException e1) {
					JOptionPane.showMessageDialog(TelaCadastro.this, "Insira uma data válida no formato dd/MM/aaaa", 
							"Aviso", JOptionPane.WARNING_MESSAGE);
				}
			}
			
		});
		panel_1.add(btnBuscarPorPerodo);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(23, 391, 690, 200);
		contentPane.add(scrollPane);
		
		table = new JTable();

		table.setModel(modelo);
		scrollPane.setViewportView(table);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 737, 23);
		contentPane.add(menuBar);
		
		JMenu mnNewMenu = new JMenu("Arquivo");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmAbrir = new JMenuItem("Abrir");
		mnNewMenu.add(mntmAbrir);
		mntmAbrir.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				JFileChooser jFileChooser = new JFileChooser();
				if (jFileChooser.showOpenDialog(TelaCadastro.this) 
						== JFileChooser.APPROVE_OPTION) {
					File file = jFileChooser.getSelectedFile();
					carregarDados(file, modelo);
						
				}
				
			}
		});
		
		JMenuItem mntmSalvar = new JMenuItem("Salvar");
		mnNewMenu.add(mntmSalvar);
		mntmSalvar.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				JFileChooser jFileChooser = new JFileChooser();
				if (jFileChooser.showSaveDialog(TelaCadastro.this) 
						== JFileChooser.APPROVE_OPTION) {
					File file = jFileChooser.getSelectedFile();
					salvarDados(file, modelo);
				}
				
			}
		});
		
		JMenuItem mntmSair = new JMenuItem("Sair");
		mntmSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				System.exit(0);
			}
		});
		mnNewMenu.add(mntmSair);
		
		
		JMenu mnNewMenuEditar = new JMenu("Editar");
		menuBar.add(mnNewMenuEditar);
		
		//-------------------- ATUALIZAR CLIENTE -----------------
		JMenuItem mntmAtualizar = new JMenuItem("Atualizar");
		mntmAtualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				int linha = table.getSelectedRow();
				if (linha < 0) {
					JOptionPane.showMessageDialog(TelaCadastro.this, "Selecione um cliente para atualizar!", 
							"Aviso", JOptionPane.WARNING_MESSAGE);
					return;
				}else {
					Cliente cliente = modelo.getCliente(linha);
					TelaAtualizar dialogo = new TelaAtualizar(TelaCadastro.this, cliente);
					dialogo.setVisible(true);
					if (dialogo.getClienteEditado() != null) {
						try {
							dao.atualizar(dialogo.getClienteEditado());
						} catch (DatabaseException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
						try {
							modelo.atualizarTabela(dao.listar());
						}catch(DatabaseException e) {
							JOptionPane.showMessageDialog(TelaCadastro.this, 
									e.getMessage(), "Alerta", 
									JOptionPane.WARNING_MESSAGE);
						}
					}
				}
			}
		});
		mnNewMenuEditar.add(mntmAtualizar);
		
		JMenu mnNewMenu_2 = new JMenu("Ferramentas");
		menuBar.add(mnNewMenu_2);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Validar dados");
		mntmNewMenuItem.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					ArrayList<Cliente> clientes = dao.listar();
					if(clientes.size() < 0) {
						JOptionPane.showMessageDialog(TelaCadastro.this, 
								"Não há clientes no banco de dados", "Aviso", 
								JOptionPane.INFORMATION_MESSAGE);
					}else {
						int val = 0;
						int non = 0;
						
						for(Cliente c : clientes) {
							if(Validar.validarNome(c.getNome()) && Validar.validarEmail(c.getEmail()) && Validar.validarTelefone(c.getTelefone())) {
								val++;
							}else non++;
						}
						
						JOptionPane.showMessageDialog(TelaCadastro.this, 
								"Total de clientes válidos: " + val + "\nTotal de clientes inválidos: " + non, "Validação concluída", 
								JOptionPane.INFORMATION_MESSAGE);
					}
				} catch (DatabaseException e1) {
					JOptionPane.showMessageDialog(TelaCadastro.this, 
							e1.getMessage(), "Alerta", 
							JOptionPane.WARNING_MESSAGE);;
				}	
			}
			
		});
		mnNewMenu_2.add(mntmNewMenuItem);
		
		//-------------------------- EXPORTAR RELATÓRIO -------------------
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Exportar relatório");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				JFileChooser jFileChooser = new JFileChooser();
				if (jFileChooser.showSaveDialog(TelaCadastro.this) 
						== JFileChooser.APPROVE_OPTION) {
					File file = jFileChooser.getSelectedFile();
					salvarRelatorio(file, modelo);
				}
			}
		});
		mnNewMenu_2.add(mntmNewMenuItem_1);
		
		//---------------- IMPORTAR CSV -------------------------------
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Importar CSV validado");
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				JFileChooser jFileChooser = new JFileChooser();
				if (jFileChooser.showOpenDialog(TelaCadastro.this) 
						== JFileChooser.APPROVE_OPTION) {
					File file = jFileChooser.getSelectedFile();
					if(!file.exists()) {
						JOptionPane.showMessageDialog(TelaCadastro.this, 
								"Arquivo inexistente", "Alerta", 
								JOptionPane.WARNING_MESSAGE);
					}else {
						carregarCSV(file, modelo);
					}
				}
			}
		});
		
		mnNewMenu_2.add(mntmNewMenuItem_2);
		
		JMenu mnNewMenu_3 = new JMenu("Sobre");
		menuBar.add(mnNewMenu_3);
		
		//--------------- IMPORTA CLIENTES DO BANCO DE DADOS -------
		try {
			modelo.atualizarTabela(dao.listar());
		}catch(DatabaseException e) {
			JOptionPane.showMessageDialog(TelaCadastro.this, 
					e.getMessage(), "Alerta", 
					JOptionPane.WARNING_MESSAGE);
		}
	}
	//---------------------- FUNÇÕES AUXILIARES -----------------------
	// FUNÇÃO AUXILIAR PARA GRAVAR O RELATÓRIO
	private void salvarRelatorio(File file, ClienteTableModel modelo) {
		try {
			fileWriter = new FileWriter(file);
			bufferedWriter = new BufferedWriter(fileWriter);
			bufferedWriter.write("RELATORIO DE CLIENTES\n");
			
			LocalDate data = LocalDate.now();
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			bufferedWriter.write("\nData de emissão: " + data.format(formato) + "\n");
			
			try {
				ArrayList<Cliente> clientes;
				clientes = dao.listar();
				int total;
				int masc = 0;
				int fem = 0;
					
				total = clientes.size();
					
				for(Cliente c : clientes) {
					if(c.getSexo().equalsIgnoreCase("Feminino"))
						fem++;
					else masc++;
				}
				bufferedWriter.write("\nTotal de clientes: " + total);
				bufferedWriter.write("\nMasculino: " + masc);
				bufferedWriter.write("\nFeminino: " + fem);
					
				bufferedWriter.newLine();
				bufferedWriter.write("\n--------------------------------------------");
				for (int i=0; i < modelo.getRowCount(); i++) {
					String nome = (String) modelo.getValueAt(i, 0);
					bufferedWriter.write("\nNome: " + nome);
					
					String telefone = (String) modelo.getValueAt(i, 1);
					bufferedWriter.write("\nTelefone: " + telefone);
						
					String email = (String) modelo.getValueAt(i, 2);
					bufferedWriter.write("\nEmail: " + email);
						
					String sexo = (String) modelo.getValueAt(i, 3);
					bufferedWriter.write("\nSexo: " + sexo);
						
					String datatext = (String) modelo.getValueAt(i, 4);
					bufferedWriter.write("\nData de cadastro: " + datatext);
			
					bufferedWriter.write("\n--------------------------------------------");
					bufferedWriter.newLine();
				}
			} catch (DatabaseException e) {
				JOptionPane.showMessageDialog(TelaCadastro.this, 
						e.getMessage(), "Alerta", 
						JOptionPane.WARNING_MESSAGE);
			}
			JOptionPane.showMessageDialog(TelaCadastro.this, 
					"Relatório exportado com sucesso", "Aviso", 
					JOptionPane.INFORMATION_MESSAGE);
		}catch(IOException e) {
			JOptionPane.showMessageDialog(TelaCadastro.this, 
					"Erro de gravação\n" + e.getMessage(), "Alerta", 
					JOptionPane.WARNING_MESSAGE);
		}finally {	
			try {
				bufferedWriter.close();
				fileWriter.close();
			} catch (IOException e) {
				JOptionPane.showMessageDialog(TelaCadastro.this, 
						e.getMessage(), "Alerta", 
						JOptionPane.WARNING_MESSAGE);
			}
			
		}
	}
	
	//--------- FUNÇÃO AUXILIAR PARA IMPORTAR ARQUIVO CSV COM VALIDAÇÃO ------------------
	private void carregarCSV(File file, ClienteTableModel modelo) {
		try {
			fileReader = new FileReader(file);
			bufferedReader = new BufferedReader(fileReader);
			String linha = bufferedReader.readLine();
			
			if(linha == null) {
				throw new IOException("Arquivo CSV vazio");
			}
			
			int val = 0;
			int non = 0;
			
			while((linha = bufferedReader.readLine()) != null) {
				String campos [] = linha.split(",");
				
				if (campos.length == 4) {
					String nome = campos[0];
					String telefone = campos[1];
					String email = campos[2];
					String sexo = campos[3];
					
					if(Validar.validarNome(nome) && Validar.validarTelefone(telefone) && Validar.validarEmail(email)) {
						Cliente cliente = new Cliente(nome, telefone, email, sexo);
						try {
							dao.inserir(cliente);
						} catch (DatabaseException e) {
							JOptionPane.showMessageDialog(TelaCadastro.this, 
									e.getMessage(), "Alerta", 
									JOptionPane.WARNING_MESSAGE);
							return;
						}
						val++;
					}else {
						non++;
					}
				} else {
					throw new IOException("Linha com quantidade incorreta de campos");
				}
			}
			
			if(val  == 0 && non == 0) {
				JOptionPane.showMessageDialog(TelaCadastro.this, 
						"Arquivo vazio", "Alerta", 
						JOptionPane.WARNING_MESSAGE);
			}else {
				try {
					modelo.atualizarTabela(dao.listar());
					JOptionPane.showMessageDialog(TelaCadastro.this, 
							String.format("Registros importados: %s\nRegistros rejeitados: %s", val, non),
							"Importação Concluída", 
							JOptionPane.INFORMATION_MESSAGE);
				}catch(DatabaseException e) {
					JOptionPane.showMessageDialog(TelaCadastro.this, 
							"Erro ao recuperar clientes da base de dados\nExcessão: " + e.getMessage(), "Alerta", 
							JOptionPane.WARNING_MESSAGE);
				}
								
			}

		}catch(IOException e) {
			JOptionPane.showMessageDialog(TelaCadastro.this, 
					"Erro de leitura\n" + e.getMessage(), "Alerta", 
					JOptionPane.WARNING_MESSAGE);
			e.printStackTrace();
		}finally {
			try {
				bufferedReader.close();
				fileReader.close();				
			}catch(IOException e) {
				e.printStackTrace();
			}
		}		
		
	}

	private void carregarDados(File file, ClienteTableModel modelo) {
		try {
			fileReader = new FileReader(file);
			bufferedReader = new BufferedReader(fileReader);
			modelo.limparDados();
			bufferedReader.readLine();
			String linha = "";
			
			while((linha = bufferedReader.readLine()) != null) {
				String campos [] = linha.split(",");
				if (campos.length == 4) {
					String nome = campos[0];
					String telefone = campos[1];
					String email = campos[2];
					String sexo = campos[3];
					
					Cliente cliente = new Cliente(nome, telefone, email, sexo);
					modelo.addCliente(cliente);	
				}
			}
		}catch(IOException e) {
			JOptionPane.showMessageDialog(TelaCadastro.this, 
					"Algo deu errado :(", "Alerta", 
					JOptionPane.WARNING_MESSAGE);
			e.printStackTrace();
		}finally {
			try {
				bufferedReader.close();
				fileReader.close();				
			}catch(IOException e) {
				e.printStackTrace();
			}
		}		
		
	}
	
	private void salvarDados(File file, ClienteTableModel modelo) {
		try {
			fileWriter = new FileWriter(file);
			bufferedWriter = new BufferedWriter(fileWriter);
			bufferedWriter.write("Nome,Telefone,Email,Sexo");
			bufferedWriter.newLine();
			for (int i=0; i < modelo.getRowCount(); i++) {
				String nome = (String) modelo.getValueAt(i, 0);
				String telefone = (String) modelo.getValueAt(i, 1);
				String email = (String) modelo.getValueAt(i, 2);
				String sexo = (String) modelo.getValueAt(i, 3);
				bufferedWriter.write(nome+","+telefone+","+
				","+email+","+sexo);
				bufferedWriter.newLine();
			}
		}catch(IOException e) {
			e.printStackTrace();
		}finally {
			try {				
				bufferedWriter.close();
				fileWriter.close();
			}catch(IOException e) {
				e.printStackTrace();
			}
		}
		
	}
}
