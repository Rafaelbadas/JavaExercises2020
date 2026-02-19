package atividade02_11;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JTextPane;
import java.awt.SystemColor;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Principal extends JFrame {
	Retorno form = new Retorno();
	Modelagem dados = new Modelagem();
	private boolean erro;
	private JPanel contentPane;
	private JTextField txtNome;
	private JTextField txtSalBruto;
	private JTextField txtHoras50;
	private JTextField txtHoras100;

	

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
	 * Create the frame.
	 */
	public Principal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblCPS = new JLabel("");
		lblCPS.setIcon(new ImageIcon(Principal.class.getResource("/atividade02_11/CPS.JPG")));
		lblCPS.setBounds(10, 11, 190, 147);
		contentPane.add(lblCPS);
		
		JTextPane txtpnEte = new JTextPane();
		txtpnEte.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtpnEte.setBackground(SystemColor.menu);
		txtpnEte.setText("Etec Professor Alfredo De Barros Santos");
		txtpnEte.setBounds(238, 70, 372, 39);
		contentPane.add(txtpnEte);
		
		JTextPane txtpnNomeDoFuncionario = new JTextPane();
		txtpnNomeDoFuncionario.setText("Nome Do Funcionario");
		txtpnNomeDoFuncionario.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnNomeDoFuncionario.setBackground(SystemColor.menu);
		txtpnNomeDoFuncionario.setBounds(10, 184, 139, 23);
		contentPane.add(txtpnNomeDoFuncionario);
		
		txtNome = new JTextField();
		txtNome.setBounds(159, 184, 190, 32);
		contentPane.add(txtNome);
		txtNome.setColumns(10);
		
		JTextPane txtpnSalarioBruto = new JTextPane();
		txtpnSalarioBruto.setText("Salario Bruto");
		txtpnSalarioBruto.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnSalarioBruto.setBackground(SystemColor.menu);
		txtpnSalarioBruto.setBounds(385, 184, 84, 23);
		contentPane.add(txtpnSalarioBruto);
		
		txtSalBruto = new JTextField();
		txtSalBruto.setColumns(10);
		txtSalBruto.setBounds(479, 184, 131, 32);
		contentPane.add(txtSalBruto);
		
		JTextPane txtpnQuantidadeHoras = new JTextPane();
		txtpnQuantidadeHoras.setText("Quantidade de Horas Extra - 50%");
		txtpnQuantidadeHoras.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnQuantidadeHoras.setBackground(SystemColor.menu);
		txtpnQuantidadeHoras.setBounds(20, 238, 215, 23);
		contentPane.add(txtpnQuantidadeHoras);
		
		JTextPane txtpnQuantidadeHoras_1 = new JTextPane();
		txtpnQuantidadeHoras_1.setText("Quantidade de Horas Extra - 100%");
		txtpnQuantidadeHoras_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnQuantidadeHoras_1.setBackground(SystemColor.menu);
		txtpnQuantidadeHoras_1.setBounds(321, 238, 223, 23);
		contentPane.add(txtpnQuantidadeHoras_1);
		
		txtHoras50 = new JTextField();
		txtHoras50.setColumns(10);
		txtHoras50.setBounds(238, 238, 70, 33);
		contentPane.add(txtHoras50);
		
		txtHoras100 = new JTextField();
		txtHoras100.setColumns(10);
		txtHoras100.setBounds(554, 238, 70, 33);
		contentPane.add(txtHoras100);
		
		JButton btnCalcular = new JButton("Calcular");
		btnCalcular.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				erro = false;
				calcular();
				if(erro == true) {
				}else {
				dados.CalcuSalHora();
				dados.CalcuHoraExtra();
				dados.CalcuGratificacao();
				dados.CalcuImpoRenda();
				dados.CalcuINSS();
				dados.CalcuLiquido();
				JOptionPane.showMessageDialog(null, dados.getNome() + "\n" + dados.getSalario()
				+ "\n" + dados.getSalHora()
				+ "\n" + dados.getHoras50()
				+ "\n" + dados.getHoras100()
				+ "\n" + dados.getGratificacao()
				+ "\n" + dados.getINSS()
				+ "\n" + dados.getImpostoRenda()
				+ "\n" + dados.getSalLiquido());
				Principal frame1 = new Principal();
				Retorno frame2 = new Retorno();
			    frame2.setLocationRelativeTo(null);
			    frame1.setVisible(false);
			 	frame2.setVisible(true);
				form.valores();
				}
			}
		});
		btnCalcular.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnCalcular.setBounds(103, 298, 146, 32);
		contentPane.add(btnCalcular);
		
		JButton btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			sair();
			}
		});
		btnSair.setFont(new Font("Tahoma", Font.PLAIN, 16));
		btnSair.setBounds(398, 298, 146, 32);
		contentPane.add(btnSair);
	}
	
	
	public void limpar() {
		txtNome.setText(null);
		txtSalBruto.setText(null);
		txtHoras50.setText(null);
		txtHoras100.setText(null);
}
	
	public void sair() {
		System.exit(0);
	}
	
	public void calcular() {
		try {
		dados.setNome(txtNome.getText());
		dados.setSalario(Double.parseDouble(txtSalBruto.getText()));
		dados.setHoras50(Double.parseDouble(txtHoras50.getText()));
		dados.setHoras100(Double.parseDouble(txtHoras100.getText()));
		}catch(NumberFormatException e) {
			erro = true;
			JOptionPane.showMessageDialog(null, "Digite números");
		}
	}
	

}
