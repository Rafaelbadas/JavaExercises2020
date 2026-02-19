package ex27_28_08;

import javax.swing.JPanel;
import java.awt.FlowLayout;
import javax.swing.JTextPane;
import java.awt.SystemColor;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JEditorPane;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import javax.swing.BorderFactory;
import javax.swing.JButton;

public class ExercicioTela extends JPanel {
	private JTextField txtNome;
	private JTextField txtPeso;
	private JTextField txtAltura;
	private JLabel lblImc;
	private JLabel lblResultado;
	
	Imc imc = new Imc();

	public ExercicioTela() {
		setLayout(null);

		
		JTextPane txtpnClculoDoIndice = new JTextPane();
		txtpnClculoDoIndice.setFont(new Font("Dialog", Font.PLAIN, 24));
		txtpnClculoDoIndice.setBackground(SystemColor.menu);
		txtpnClculoDoIndice.setText("C\u00E1lculo do indice de Massa Corporal");
		txtpnClculoDoIndice.setBounds(20, 5, 401, 38);
		add(txtpnClculoDoIndice);
		
		JTextPane txtpnNome = new JTextPane();
		txtpnNome.setFont(new Font("Tahoma", Font.PLAIN, 23));
		txtpnNome.setBackground(SystemColor.menu);
		txtpnNome.setText("Nome:");
		txtpnNome.setBounds(20, 54, 73, 34);
		add(txtpnNome);
		
		txtNome = new JTextField();
		txtNome.setBounds(103, 54, 86, 34);
		add(txtNome);
		txtNome.setColumns(10);
		
		JTextPane txtpnPeso = new JTextPane();
		txtpnPeso.setText("Peso:");
		txtpnPeso.setFont(new Font("Tahoma", Font.PLAIN, 23));
		txtpnPeso.setBackground(SystemColor.menu);
		txtpnPeso.setBounds(380, 54, 62, 34);
		add(txtpnPeso);
		
		txtPeso = new JTextField();
		txtPeso.setBounds(452, 54, 86, 34);
		add(txtPeso);
		txtPeso.setColumns(10);
		
		JTextPane txtpnAltura = new JTextPane();
		txtpnAltura.setText("Altura:");
		txtpnAltura.setFont(new Font("Tahoma", Font.PLAIN, 23));
		txtpnAltura.setBackground(SystemColor.menu);
		txtpnAltura.setBounds(199, 54, 75, 34);
		add(txtpnAltura);
		
		txtAltura = new JTextField();
		txtAltura.setColumns(10);
		txtAltura.setBounds(284, 54, 86, 34);
		add(txtAltura);
		
		JTextPane txtpnImc = new JTextPane();
		txtpnImc.setText("Imc:");
		txtpnImc.setFont(new Font("Tahoma", Font.PLAIN, 23));
		txtpnImc.setBackground(SystemColor.menu);
		txtpnImc.setBounds(39, 99, 54, 34);
		add(txtpnImc);
		
		JTextPane txtpnResultado = new JTextPane();
		txtpnResultado.setFont(new Font("Tahoma", Font.PLAIN, 13));
		txtpnResultado.setText("Resultado:");
		txtpnResultado.setBackground(SystemColor.menu);
		txtpnResultado.setBounds(20, 190, 68, 22);
		add(txtpnResultado);
		
		JButton btnCalcular = new JButton("Calcular");
		btnCalcular.setForeground(SystemColor.infoText);
		btnCalcular.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btnCalcular.setBounds(20, 276, 153, 43);
		add(btnCalcular);
		
		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btnLimpar.setBounds(199, 276, 164, 43);
		add(btnLimpar);
		
		JButton btnSair = new JButton("Sair");
		btnSair.setFont(new Font("Tahoma", Font.PLAIN, 17));
		btnSair.setBounds(385, 276, 153, 43);
		add(btnSair);
		
		lblResultado = new JLabel("");
		lblResultado.setBackground(Color.DARK_GRAY);
		lblResultado.setBounds(20, 223, 518, 42);
        Border border = BorderFactory.createLineBorder(Color.BLACK, 1);
        lblResultado.setBorder(border);
		add(lblResultado);
		
		lblImc = new JLabel("");
		lblImc.setBackground(Color.DARK_GRAY);
		lblImc.setBounds(103, 99, 86, 34);
        Border border2 = BorderFactory.createLineBorder(Color.BLACK, 1);
        lblImc.setBorder(border2);
		add(lblImc);

	}
	
	public void pegarDados() {
		imc.setNome(txtNome.getText());
		imc.setPeso(Double.parseDouble(txtPeso.getText()));
		imc.setAltura(Double.parseDouble(txtAltura.getText()));
	}
	
	public void calcular() {
		imc.setImc(imc.getPeso() / (Math.pow(imc.getAltura(), 2)));
		
		if(imc.getImc() <= 18.9) {
			imc.setResultado("Muito magro");
		} else 	if(imc.getImc() <= 24.9) {
			imc.setResultado("Normal");
		} else 	if(imc.getImc() <= 29.9) {
			imc.setResultado("Sobrepeso");
		} else 	if(imc.getImc() <= 39.9) {
			imc.setResultado("Obeso");
		} else {
			imc.setResultado("Obesidade grave");
		}
	}
	
	
	public void exibir() {
		lblImc.setText(String.valueOf(imc.getImc()));
		lblResultado.setText(imc.getNome() + ", você está"  + imc.getResultado());
	}
}
