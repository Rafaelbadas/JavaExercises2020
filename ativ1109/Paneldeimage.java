package ativ1109;

import javax.swing.JPanel;
import javax.swing.JTextPane;
import java.awt.SystemColor;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

public class Paneldeimage extends JPanel {
	private JLabel lblNewLabel;
	private JTextPane txtpnTesteDePassagem;
	private JButton btnAnterior;
	private JButton btnProximo;
	private JButton btnEncerrar;
	private JTextPane txtpnImg;
	/**
	 * Create the panel.
	 */
	public Paneldeimage() {
		setLayout(null);
		
		txtpnTesteDePassagem = new JTextPane();
		txtpnTesteDePassagem.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpnTesteDePassagem.setText("Teste de Passagem");
		txtpnTesteDePassagem.setBackground(SystemColor.menu);
		txtpnTesteDePassagem.setBounds(118, 11, 167, 28);
		add(txtpnTesteDePassagem);
		
		btnAnterior = new JButton("Anterior");
		btnAnterior.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnAnterior.setBounds(27, 336, 100, 37);
		add(btnAnterior);
		
		btnProximo = new JButton("Proximo");
		btnProximo.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnProximo.setBounds(153, 336, 100, 37);
		add(btnProximo);
		
		btnEncerrar = new JButton("Encerrar");
		btnEncerrar.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnEncerrar.setBounds(274, 336, 100, 37);
		add(btnEncerrar);
		
		lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon(Paneldeimage.class.getResource("/imagens/abacaxi.jpg")));
		lblNewLabel.setBounds(42, 50, 326, 258);
		add(lblNewLabel);
		


	}

}
