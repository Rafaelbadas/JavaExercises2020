package menu13_11;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import atividade02_11.Principal;
import atividade02_11.Retorno;
import ativimagens.Imagens2709;

import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.SystemColor;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DropMode;
import javax.swing.JTextPane;

public class Logan extends JFrame {

	private JLabel lblNewLabel;
	private JPanel contentPane;
	private JTextField tfTitulo;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Logan frame = new Logan();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Logan() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 410);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(Logan.class.getResource("/menu13_11/logan.jpg")));
		lblNewLabel.setBounds(10, 11, 270, 330);
		contentPane.add(lblNewLabel);
		
		tfTitulo = new JTextField();
		tfTitulo.setEnabled(false);
		tfTitulo.setBackground(SystemColor.menu);
		tfTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		tfTitulo.setFont(new Font("Tahoma", Font.PLAIN, 23));
		tfTitulo.setText("Logan (Filme)");
		tfTitulo.setBounds(290, 11, 284, 44);
		contentPane.add(tfTitulo);
		tfTitulo.setColumns(10);
		
		JButton btnVoltar = new JButton("Voltar");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				retornar();
			}
		});
		btnVoltar.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btnVoltar.setBounds(379, 326, 118, 34);
		contentPane.add(btnVoltar);
		
		JTextPane txtpnOCampeonatoBrasileiro = new JTextPane();
		txtpnOCampeonatoBrasileiro.setEnabled(false);
		txtpnOCampeonatoBrasileiro.setBackground(SystemColor.menu);
		txtpnOCampeonatoBrasileiro.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtpnOCampeonatoBrasileiro.setText("Logan é um filme canado-australiano-estadunidense de 2017, dos gêneros ação, drama e ficção científica, dirigido por James Mangold, com base no personagem da Marvel Comics, Wolverine. É o décimo da série de filmes dos X-Men e o terceiro e último filme focado no Wolverine, antecedido por X-Men Origens: Wolverine (2009) e The Wolverine (2013).");
		txtpnOCampeonatoBrasileiro.setBounds(290, 66, 284, 249);
		contentPane.add(txtpnOCampeonatoBrasileiro);
	}
	
	
	public void retornar() {
		final Menu frame1 = new Menu();
		this.dispose();
		frame1.setVisible(true);
	}
}
