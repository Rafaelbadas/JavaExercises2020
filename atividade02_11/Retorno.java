package atividade02_11;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.JTextPane;
import java.awt.SystemColor;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class Retorno extends JFrame {
	Modelagem dados = new Modelagem();
	
	private JPanel contentPane;
	
	private JLabel nome;
	private JLabel lblSalBruto;
	private JLabel lblsalariohora ;
	private JLabel lblhoras50;
	private JLabel lblhoras100;
	private JLabel Lblinss;
	private JLabel Lblgratificacao;
	private JLabel Lblimposto;
	private JLabel Lblsalliquido;
	
	private String dfSalBruto;
	private String dfSalHora;
	private String dfHoras50;
	private String dfHoras100;
	private String dfINSS;
	private String dfGrati;
	private String dfimporen;
	private String dfSalLiqu;


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Retorno frame = new Retorno();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});

	}

	public Retorno() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 595, 456);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JTextPane txtpnEtecProfessorAlfredo = new JTextPane();
		txtpnEtecProfessorAlfredo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtpnEtecProfessorAlfredo.setText("Etec Professor Alfredo de Barros Santos");
		txtpnEtecProfessorAlfredo.setBackground(SystemColor.menu);
		txtpnEtecProfessorAlfredo.setBounds(10, 31, 365, 29);
		contentPane.add(txtpnEtecProfessorAlfredo);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(Retorno.class.getResource("/atividade02_11/CPS.JPG")));
		lblNewLabel.setBounds(385, 11, 189, 133);
		contentPane.add(lblNewLabel);
		
		JTextPane txtpnNomeDoFuncionario = new JTextPane();
		txtpnNomeDoFuncionario.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnNomeDoFuncionario.setText("Nome do Funcion\u00E1rio");
		txtpnNomeDoFuncionario.setBackground(SystemColor.menu);
		txtpnNomeDoFuncionario.setBounds(10, 86, 144, 29);
		contentPane.add(txtpnNomeDoFuncionario);
		
		nome = new JLabel("");
		nome.setEnabled(false);
		nome.setBorder(new LineBorder(Color.BLACK,1));
		nome.setBackground(Color.WHITE);
		nome.setBounds(164, 86, 189, 29);
		contentPane.add(nome);
		
		JTextPane txtpnSalarioBruto = new JTextPane();
		txtpnSalarioBruto.setText("Sal\u00E1rio Bruto");
		txtpnSalarioBruto.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnSalarioBruto.setBackground(SystemColor.menu);
		txtpnSalarioBruto.setBounds(10, 145, 144, 29);
		contentPane.add(txtpnSalarioBruto);
		
		lblSalBruto = new JLabel("");
		lblSalBruto.setBounds(164, 145, 80, 29);
		contentPane.add(lblSalBruto);
		
		lblsalariohora = new JLabel("");
		lblsalariohora.setBounds(445, 145, 80, 29);
		contentPane.add(lblsalariohora);
		
		JTextPane txtpnSalrioPorHora = new JTextPane();
		txtpnSalrioPorHora.setText("Sal\u00E1rio Por Hora");
		txtpnSalrioPorHora.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnSalrioPorHora.setBackground(SystemColor.menu);
		txtpnSalrioPorHora.setBounds(291, 145, 144, 29);
		contentPane.add(txtpnSalrioPorHora);
		
		JTextPane txtpnHorasExtras = new JTextPane();
		txtpnHorasExtras.setText("Horas Extras - 50%");
		txtpnHorasExtras.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnHorasExtras.setBackground(SystemColor.menu);
		txtpnHorasExtras.setBounds(10, 210, 144, 29);
		contentPane.add(txtpnHorasExtras);
		
		lblhoras50 = new JLabel("");
		lblhoras50.setBounds(164, 210, 80, 29);
		contentPane.add(lblhoras50);
		
		lblhoras100 = new JLabel("");
		lblhoras100.setBounds(445, 210, 80, 29);
		contentPane.add(lblhoras100);
		
		JTextPane txtpnHorasExtras_2 = new JTextPane();
		txtpnHorasExtras_2.setText("Horas Extras - 100%");
		txtpnHorasExtras_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnHorasExtras_2.setBackground(SystemColor.menu);
		txtpnHorasExtras_2.setBounds(291, 210, 144, 29);
		contentPane.add(txtpnHorasExtras_2);
		
		JTextPane txtpnInss = new JTextPane();
		txtpnInss.setText("INSS");
		txtpnInss.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnInss.setBackground(SystemColor.menu);
		txtpnInss.setBounds(10, 276, 144, 29);
		contentPane.add(txtpnInss);
		
		Lblinss = new JLabel("");
		Lblinss.setBounds(164, 276, 80, 29);
		contentPane.add(Lblinss);
		
		Lblgratificacao = new JLabel("");
		Lblgratificacao.setBounds(445, 276, 80, 29);
		contentPane.add(Lblgratificacao);
		
		JTextPane txtpnGratificao = new JTextPane();
		txtpnGratificao.setText("Gratifica\u00E7\u00E3o");
		txtpnGratificao.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnGratificao.setBackground(SystemColor.menu);
		txtpnGratificao.setBounds(291, 276, 144, 29);
		contentPane.add(txtpnGratificao);
		
		JTextPane txtpnImpostoDeRenda = new JTextPane();
		txtpnImpostoDeRenda.setText("Imposto de Renda");
		txtpnImpostoDeRenda.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnImpostoDeRenda.setBackground(SystemColor.menu);
		txtpnImpostoDeRenda.setBounds(10, 333, 144, 29);
		contentPane.add(txtpnImpostoDeRenda);
		
		Lblimposto = new JLabel("");
		Lblimposto.setBounds(164, 333, 80, 29);
		contentPane.add(Lblimposto);
		
		Lblsalliquido = new JLabel("");
		Lblsalliquido.setBounds(445, 333, 80, 29);
		contentPane.add(Lblsalliquido);
		
		JTextPane txtpnSalLiquido = new JTextPane();
		txtpnSalLiquido.setText("Sal\u00E1rio Liquido");
		txtpnSalLiquido.setFont(new Font("Tahoma", Font.PLAIN, 14));
		txtpnSalLiquido.setBackground(SystemColor.menu);
		txtpnSalLiquido.setBounds(291, 333, 144, 29);
		contentPane.add(txtpnSalLiquido);
		
		JButton btnNewButton = new JButton("Retornar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				retornar();
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton.setBounds(218, 373, 135, 23);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("New button");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				valores();
			}
		});
		btnNewButton_1.setBounds(418, 373, 89, 23);
		contentPane.add(btnNewButton_1);
	}
	
	public void retornar() {
		final Principal frame1 = new Principal();
		this.dispose();
	}
	
	public void valores() {
		dfSalBruto = new DecimalFormat("###,##").format(dados.getSalario());
		dfSalHora = new DecimalFormat("###,##").format(dados.getSalHora());
		dfHoras50 = new DecimalFormat("###,##").format(dados.getHoras50());
		dfHoras100 = new DecimalFormat("###,##").format(dados.getHoras100());
		dfINSS = new DecimalFormat("###,##").format(dados.getINSS());
		dfGrati = new DecimalFormat("###,##").format(dados.getGratificacao());
		dfimporen = new DecimalFormat("###,##").format(dados.getImpostoRenda());
		dfSalLiqu = new DecimalFormat("###,##").format(dados.getSalLiquido());
		
		JOptionPane.showMessageDialog(null, dados.getNome());
		
		nome.setText(dados.getNome());
		lblSalBruto.setText(dfSalBruto);
		lblsalariohora.setText(dfSalHora);
		lblhoras50.setText(dfHoras50);
		lblhoras100.setText(dfHoras100);
		Lblinss.setText(dfINSS);
		Lblgratificacao.setText(dfGrati);
		Lblimposto.setText(dfimporen);
		Lblsalliquido.setText(dfSalLiqu);
		
	}
}
