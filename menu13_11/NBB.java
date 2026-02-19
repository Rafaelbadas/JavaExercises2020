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

public class NBB extends JFrame {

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
					NBB frame = new NBB();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public NBB() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 410);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(NBB.class.getResource("/menu13_11/NBB.png")));
		lblNewLabel.setBounds(10, 11, 270, 330);
		contentPane.add(lblNewLabel);
		
		tfTitulo = new JTextField();
		tfTitulo.setEnabled(false);
		tfTitulo.setBackground(SystemColor.menu);
		tfTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		tfTitulo.setFont(new Font("Tahoma", Font.PLAIN, 23));
		tfTitulo.setText("NBB");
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
		txtpnOCampeonatoBrasileiro.setText("O Novo Basquete Brasil (NBB) é uma competição brasileira de basquetebol masculino, organizado pela Liga Nacional de Basquete e chancelado pela Confederação Brasileira de Basketball. É considerado o Campeonato Brasileiro de Basquete Masculino, substituindo o antigo Campeonato Nacional de Basquete. O NBB é reconhecido pela FIBA (Federação Internacional de Basquete) como a liga de basquete do Brasil.");
		txtpnOCampeonatoBrasileiro.setBounds(290, 66, 284, 249);
		contentPane.add(txtpnOCampeonatoBrasileiro);
	}
	
	
	public void retornar() {
		final Menu frame1 = new Menu();
		this.dispose();
		frame1.setVisible(true);
	}
}
