package br.edu.ifcvideira.controllers.views;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import br.edu.ifcvideira.DAOs.EnderecoDao;
import br.edu.ifcvideira.beans.Endereco;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JTextArea;
import javax.swing.JPasswordField;

public class EnderecoView extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textRua;
	private JTextField textCidade;
	private JTextField textNumero;
	private JTextField textEstado;
	private JTextField textPNome;
	private JTextField textPCodigo;
	private JTable table;
	
	private List<Object> endereco = new ArrayList<Object>();
	
	Endereco end = new Endereco();
	EnderecoDao endDao = new EnderecoDao();
	
	private JTextField textCodigo;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EnderecoView frame = new EnderecoView();
					frame.setVisible(true);
				} catch (Exception e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				}
			}
		});
	}

	public EnderecoView() {
		addWindowListener(new WindowAdapter() {
			public void windowOpened(WindowEvent arg0) {
				atualizarTabela();
				limpar();
			}
		});
		setTitle("Cadastro Clientes");
		setResizable(false);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 490, 518);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNmDaCasa = new JLabel("Nome da Rua:");
		lblNmDaCasa.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		lblNmDaCasa.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNmDaCasa.setBounds(10, 10, 112, 20);
		contentPane.add(lblNmDaCasa);
		
		textRua = new JTextField();
		textRua.setColumns(10);
		textRua.setBounds(149, 10, 315, 20);
		contentPane.add(textRua);
		
		textCidade = new JTextField();
		textCidade.setColumns(10);
		textCidade.setBounds(149, 120, 147, 20);
		contentPane.add(textCidade);
		
		JLabel lblNmDaCasa_1 = new JLabel("Nm Da Casa:");
		lblNmDaCasa_1.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		lblNmDaCasa_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNmDaCasa_1.setBounds(10, 65, 112, 20);
		contentPane.add(lblNmDaCasa_1);
		
		JLabel lblCidade = new JLabel("Cidade:");
		lblCidade.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		lblCidade.setHorizontalAlignment(SwingConstants.RIGHT);
		lblCidade.setBounds(44, 119, 59, 20);
		contentPane.add(lblCidade);
		
		textNumero = new JTextField();
		textNumero.setColumns(10);
		textNumero.setBounds(149, 65, 147, 20);
		contentPane.add(textNumero);
		
		JButton cadastrar = new JButton("Cadastrar");
		cadastrar.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		cadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				try {
					
					//atribui��o dos valores dos campos para o objeto cliente
					end.setRuaend(textRua.getText());
					end.setCidadeend(textCidade.getText());
					end.setEstadoend(textEstado.getText());
					end.setNumcsend(Integer.parseInt(textNumero.getText()));
					// chamada do m�todo de cadastro na classe Dao
					endDao.cadastrarEndereco(end);
					
				} catch (Exception e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				}
				atualizarTabela();
				limpar();
			}
		});
		cadastrar.setBackground(SystemColor.controlHighlight);
		cadastrar.setBounds(317, 64, 147, 21);
		contentPane.add(cadastrar);
		
		JButton alterar = new JButton("Alterar");
		alterar.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		alterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (table.getSelectedRow() != -1){
					try {
						  
						//atribui��o dos valores dos campos para o objeto cliente
						
						end.setRuaend(textRua.getText());
						end.setCidadeend(textCidade.getText());
						end.setEstadoend(textEstado.getText());
						end.setNumcsend(Integer.parseInt(textNumero.getText()));
						// chamada do m�todo de altera��o na classe Dao
						endDao.alterarEndereco(end);
						
		
					} catch (Exception e1) {
						JOptionPane.showMessageDialog(null, e1.getMessage());
					}
					atualizarTabela();
					limpar();
				}
				
				else{
					JOptionPane.showMessageDialog(null, "Nenhuma linha selecionada");
				}
			}
		});
		alterar.setBackground(SystemColor.controlHighlight);
		alterar.setBounds(317, 92, 147, 21);
		contentPane.add(alterar);
		
		JLabel lblEstado = new JLabel("Estado:");
		lblEstado.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		lblEstado.setHorizontalAlignment(SwingConstants.RIGHT);
		lblEstado.setBounds(44, 92, 59, 20);
		contentPane.add(lblEstado);
		
		JButton limpar = new JButton("Limpar");
		limpar.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		limpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limpar();
			}
		});
		limpar.setBackground(SystemColor.controlHighlight);
		limpar.setBounds(317, 36, 147, 21);
		contentPane.add(limpar);
		
		textEstado = new JTextField();
		textEstado.setColumns(10);
		textEstado.setBounds(149, 93, 147, 20);
		contentPane.add(textEstado);
		
		JButton excluir = new JButton("Excluir");
		excluir.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		excluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (table.getSelectedRow() != -1){
					Object[] options3 = {"Excluir", "Cancelar"};
					if(JOptionPane.showOptionDialog(null, "Tem certeza que deseja excluir o registro:\n>   " 
							+ table.getValueAt(table.getSelectedRow(), 0) + "   -   "
							+ table.getValueAt(table.getSelectedRow(), 4), null,
							JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options3, options3[0]) == 0){
						try {
						
							//atribui��o do valor do campo c�digo para o objeto cliente
							end.setCdendereco(Integer.parseInt(textCodigo.getText()));
							
							// chamada do m�todo de exclus�o na classe Dao passando como par�metro o c�digo do cliente para ser exclu�do
							endDao.deletarEndereco(end);
							
						
							atualizarTabela();
							limpar();
						} catch (Exception e1) {
							JOptionPane.showMessageDialog(null, e1.getMessage());
						}
					}
				}
				else{
					JOptionPane.showMessageDialog(null, "Nenhuma linha selecionada");
				}
			}
		});
		excluir.setBackground(SystemColor.controlHighlight);
		excluir.setBounds(317, 119, 147, 21);
		contentPane.add(excluir);
		
		JLabel label_5 = new JLabel("Busca:");
		label_5.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		label_5.setHorizontalAlignment(SwingConstants.RIGHT);
		label_5.setBounds(23, 158, 46, 20);
		contentPane.add(label_5);
		
		JLabel label_8 = new JLabel("Endereços Cadastrados:");
		label_8.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		label_8.setBounds(10, 257, 156, 20);
		contentPane.add(label_8);
		
		JButton sair = new JButton("Sair");
		sair.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		sair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				sair();
			}
		});
		sair.setBackground(SystemColor.controlHighlight);
		sair.setBounds(138, 440, 173, 39);
		contentPane.add(sair);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 279, 454, 156);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.addMouseListener(new MouseAdapter() {
			public void mousePressed(MouseEvent arg0) {
				setCamposFromTabela();
			}
		});
		scrollPane.setViewportView(table);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Codigo","Rua","Numero da casa" ,"Estado", "Cidade"
			}
		));
		
		JLabel lblCodigo = new JLabel("Codigo:");
		lblCodigo.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		lblCodigo.setHorizontalAlignment(SwingConstants.RIGHT);
		lblCodigo.setBounds(44, 36, 59, 20);
		contentPane.add(lblCodigo);
		
		textCodigo = new JTextField();
		textCodigo.setHorizontalAlignment(SwingConstants.LEFT);
		textCodigo.setText("0");
		textCodigo.setEditable(false);
		textCodigo.setColumns(10);
		textCodigo.setBounds(149, 37, 147, 20);
		contentPane.add(textCodigo);
		
		JSeparator separator_1 = new JSeparator();
		separator_1.setForeground(Color.LIGHT_GRAY);
		separator_1.setBounds(10, 153, 384, 2);
		contentPane.add(separator_1);
		
		JLabel label_6 = new JLabel("C\u00F3digo:");
		label_6.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		label_6.setBounds(23, 186, 46, 20);
		contentPane.add(label_6);
		label_6.setHorizontalAlignment(SwingConstants.RIGHT);
		
		textPCodigo = new JTextField();
		textPCodigo.setBounds(79, 186, 315, 20);
		contentPane.add(textPCodigo);
		textPCodigo.addCaretListener(new CaretListener() {
			public void caretUpdate(CaretEvent e) {
				
				//atualizar a tabela apenas com valores correspondentes aos digitados no campo de busca por codigo
				TableRowSorter<TableModel> filtro = null;  
				DefaultTableModel model = (DefaultTableModel) table.getModel();  
				filtro = new TableRowSorter<TableModel>(model);  
				table.setRowSorter(filtro);
				
				if (textPCodigo.getText().length() == 0) {
					filtro.setRowFilter(null);
				} else {  
					filtro.setRowFilter(RowFilter.regexFilter(textPCodigo.getText(), 0));  
				}  
			}
		});
		textPCodigo.setColumns(10);
		
		textPNome = new JTextField();
		textPNome.setBounds(79, 213, 315, 20);
		contentPane.add(textPNome);
		textPNome.addCaretListener(new CaretListener() {
			public void caretUpdate(CaretEvent arg0) {
				
				//atualizar a tabela apenas com valores correspondentes aos digitados no campo de busca por nome
				TableRowSorter<TableModel> filtro = null;  
				DefaultTableModel model = (DefaultTableModel) table.getModel();  
				filtro = new TableRowSorter<TableModel>(model);  
				table.setRowSorter(filtro); 
				
				if (textPNome.getText().length() == 0) {
					filtro.setRowFilter(null);
				} else {  
					filtro.setRowFilter(RowFilter.regexFilter("(?i)" + textPNome.getText(), 1));  
				}  
				
			}
		});
		textPNome.setColumns(10);
		
		JLabel label_7 = new JLabel("Nome:");
		label_7.setFont(new Font("Trebuchet MS", Font.BOLD | Font.ITALIC, 12));
		label_7.setBounds(23, 214, 46, 20);
		contentPane.add(label_7);
		label_7.setHorizontalAlignment(SwingConstants.RIGHT);
		
		JSeparator separator = new JSeparator();
		separator.setForeground(Color.LIGHT_GRAY);
		separator.setBounds(10, 244, 384, 2);
		contentPane.add(separator);
	}

	public void sair() {
		System.exit(0);
	}

	public void setCamposFromTabela() {
		textCodigo.setText(String.valueOf(table.getValueAt(table.getSelectedRow(), 0)));
		textCidade.setText(String.valueOf(table.getValueAt(table.getSelectedRow(), 1)));
		textNumero.setText(String.valueOf(table.getValueAt(table.getSelectedRow(), 2)));
		textRua.setText(String.valueOf(table.getValueAt(table.getSelectedRow(), 3)));
		textEstado.setText(String.valueOf(table.getValueAt(table.getSelectedRow(), 4)));
	}

	public void limpar() {
		textCidade.setText(null);
		textRua.setText(null);
		textNumero.setText(null);
		textEstado.setText(null);
		try {
			textCodigo.setText(String.valueOf(endDao.retornarProximoCodigoEndereco()));
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
		}
	}

	public void atualizarTabela() {
		try {
			endereco = endDao.buscarTodos();
			DefaultTableModel model = (DefaultTableModel) table.getModel();
			model.setNumRows(0);
		for (int x=0; x!=endereco.size(); x++)
			{
				model.addRow((Object[]) endereco.get(x));
			}
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, e.getMessage());
		}
	}
}






























