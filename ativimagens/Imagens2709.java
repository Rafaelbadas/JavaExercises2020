package ativimagens;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Imagens2709 extends JFrame {
	private JPanel contentPane;
	private int controle = 0;
	private int selecaoimagem;
	private JButton btnAnterior;
	private JButton btnProximo;
	private JLabel lblImagem;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Imagens2709 frame = new Imagens2709();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Imagens2709() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 470);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblImagem= new JLabel("");
		lblImagem.setIcon(new ImageIcon(Imagens2709.class.getResource("/ativimagens/lima.jpg")));
		lblImagem.setBounds(33, 11, 375, 320);
		contentPane.add(lblImagem);
		
		btnAnterior = new JButton("Anterior");
		btnAnterior.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			if(controle == 0) {
				controle = 1;
			}
			btnProximo.setEnabled(true);
			lblImagem.setText(null);
			controle--;
			exibir();
			}
		});
		btnAnterior.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnAnterior.setBounds(33, 342, 133, 42);
		contentPane.add(btnAnterior);
		
		btnProximo = new JButton("Proximo");
		btnProximo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			btnAnterior.setEnabled(true);
			lblImagem.setText(null);
			controle++;
			exibir();
				
			}
		});
		btnProximo.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnProximo.setBounds(275, 342, 133, 42);
		contentPane.add(btnProximo);
	}

	public void exibir() {
		switch(controle) {
		case 0:
		lblImagem.setIcon(new ImageIcon(Imagens2709.class.getResource("/ativimagens/lima.jpg")));
		btnAnterior.setEnabled(false);
		break;
		case 1:
		lblImagem.setIcon(new ImageIcon(Imagens2709.class.getResource("/ativimagens/cachorro.png")));
		break;
		case 2:
		lblImagem.setIcon(new ImageIcon(Imagens2709.class.getResource("/ativimagens/maca.jpg")));
		btnProximo.setEnabled(false);
		break;
		}
	}
}
