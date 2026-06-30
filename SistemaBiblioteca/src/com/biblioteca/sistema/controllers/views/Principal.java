package br.edu.ifcvideira.controllers.views;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.Color;


public class Principal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	AutorView av = new AutorView();
	ClienteView cv = new ClienteView();
	GeneroView gv = new GeneroView();
	LivroView lv = new LivroView();
	FornecedorView fv = new FornecedorView();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Principal frame = new Principal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame./br/edu/ifcvideira/imgs/mao.jp
	 */
	public Principal() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Principal.class.getResource("/br/edu/ifcvideira/img/mao.jpg")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
//		JLabel lblNewLabel1 = new JLabel("");
//		lblNewLabel1.setIcon(new ImageIcon(Principal.class.getResource("/br/edu/ifcvideira/imgs/mao.jpg")));
//		lblNewLabel1.setBounds(-82, -148, 1030, 661);
//		contentPane.add(lblNewLabel1);

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		JButton btnCliente = new JButton("Cliente");
		btnCliente.setBackground(new Color(255, 198, 140));
		btnCliente.setBounds(22, 103, 99, 23);
		btnCliente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cv.setVisible(true);			}
		});
		
		JButton btnGenero = new JButton("Gênero");
		btnGenero.setBackground(new Color(255, 198, 140));
		
		btnGenero.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				gv.setVisible(true);
			}
		});
		
		btnGenero.setBounds(22, 71, 99, 23);
		contentPane.add(btnGenero);
		contentPane.add(btnCliente);
		
		JButton btnCliente_1_1 = new JButton("Livro");
		btnCliente_1_1.setBackground(new Color(255, 198, 140));
		
		btnCliente_1_1.setBounds(22, 132, 99, 23);
		btnCliente_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lv.setVisible(true);
			}
		});
		contentPane.add(btnCliente_1_1);
		
		JButton btnCliente_1_1_1 = new JButton("Fornecedor");
		btnCliente_1_1_1.setBackground(new Color(255, 198, 140));
		btnCliente_1_1_1.setBounds(22, 160, 99, 23);
		btnCliente_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				fv.setVisible(true);
			}
		});
		contentPane.add(btnCliente_1_1_1);
		
		JLabel lblNewLabel = new JLabel("BIBLIOTECA");
		lblNewLabel.setBounds(163, 11, 150, 23);
		lblNewLabel.setFont(new Font("Bookman Old Style", Font.BOLD, 17));
		contentPane.add(lblNewLabel);
		
		JButton genero = new JButton("Cliente");
		genero.setBounds(22, 71, 89, 23);
		contentPane.add(genero);
		
		JButton btnNewButton = new JButton("Autor");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				av.setVisible(true);
			}
		});
		btnNewButton.setBackground(new Color(255, 198, 140));
		btnNewButton.setBounds(22, 39, 99, 23);
		contentPane.add(btnNewButton);
		
		JButton btnGenero_1 = new JButton("Gênero");
		btnGenero_1.setBackground(new Color(255, 198, 140));
		btnGenero_1.setBounds(22, 39, 89, 23);
		contentPane.add(btnGenero_1);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon(Principal.class.getResource("/br/edu/ifcvideira/img/c151fe27c64188aa9a0a801339780cea (1).jpg")));
		lblNewLabel_1.setBounds(-127, -59, 590, 426);
		contentPane.add(lblNewLabel_1);
	}
}
