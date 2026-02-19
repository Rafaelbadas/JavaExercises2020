package imagens27_09;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import ativ1109.Paneldeimage;

import javax.swing.JTextPane;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;

public class AtividadeImagens extends JFrame {

	private JPanel contentPane;

	
	private static final long serialVersionUID = 1L;
	private JTextField textNota1;
	private JTextField textNota2;
	private JTextField textAulas;
	private JTextField textAulasFreq;
	private JTextField textNome;
	private JButton btnSair;
	
	private double nota1;
	private double nota2;
	private double aulas;
	private double aulasfrequentadas;
	private String nome;
	private double i;
	private double u;
	private double media;
	private String decimalFormat;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AtividadeImagens frame = new AtividadeImagens();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	public AtividadeImagens() {
		setAlwaysOnTop(true);
		getContentPane().setLayout(null);
		
		JTextPane txtpnVerificarAluno = new JTextPane();
		txtpnVerificarAluno.setBackground(SystemColor.menu);
		txtpnVerificarAluno.setText("Verificar Aluno");
		txtpnVerificarAluno.setFont(new Font("Tahoma", Font.PLAIN, 30));
		txtpnVerificarAluno.setBounds(128, 11, 201, 49);
		getContentPane().add(txtpnVerificarAluno);
		
		textNota1 = new JTextField();
		textNota1.setBounds(37, 124, 99, 35);
		getContentPane().add(textNota1);
		textNota1.setColumns(10);
		
		textNota2 = new JTextField();
		textNota2.setColumns(10);
		textNota2.setBounds(281, 124, 99, 35);
		getContentPane().add(textNota2);
		
		textAulas = new JTextField();
		textAulas.setColumns(10);
		textAulas.setBounds(37, 239, 99, 35);
		getContentPane().add(textAulas);
		
		textAulasFreq = new JTextField();
		textAulasFreq.setColumns(10);
		textAulasFreq.setBounds(281, 246, 99, 35);
		getContentPane().add(textAulasFreq);
		
		textNome = new JTextField();
		textNome.setColumns(10);
		textNome.setBounds(37, 338, 201, 35);
		getContentPane().add(textNome);
		
		JButton btnCadastrar = new JButton("Cadastrar");
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			cadastrar();
			}
		});
		btnCadastrar.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnCadastrar.setBounds(37, 384, 127, 42);
		getContentPane().add(btnCadastrar);
		
		JButton btnCalcularMedia = new JButton("Calcular Media");
		btnCalcularMedia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			calcularmedia();
			}
		});
		btnCalcularMedia.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnCalcularMedia.setBounds(37, 437, 183, 42);
		getContentPane().add(btnCalcularMedia);
		
		JButton btnCalcularFrequncia = new JButton("Calcular Frequ\u00EAncia");
		btnCalcularFrequncia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			frequencia();
			}
		});
		btnCalcularFrequncia.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnCalcularFrequncia.setBounds(37, 490, 209, 42);
		getContentPane().add(btnCalcularFrequncia);
		
		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			limpar();
			}
		});
		btnLimpar.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnLimpar.setBounds(174, 384, 122, 42);
		getContentPane().add(btnLimpar);
		
		btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			sair();
			JOptionPane.showMessageDialog(null, "Bom noite");
			}
		});
		btnSair.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnSair.setBounds(319, 384, 107, 42);
		getContentPane().add(btnSair);
		
		JButton btnVerificarSituaop = new JButton("Verificar Situa\u00E7\u00E3o");
		btnVerificarSituaop.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				verificar();
			}
		});
		btnVerificarSituaop.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnVerificarSituaop.setBounds(243, 437, 183, 42);
		getContentPane().add(btnVerificarSituaop);
		
		JButton btnExibir = new JButton("Exibir");
		btnExibir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			exibir();
			}
		});
		btnExibir.setFont(new Font("Tahoma", Font.PLAIN, 19));
		btnExibir.setBounds(313, 490, 113, 42);
		getContentPane().add(btnExibir);
		
		JTextPane txtpnNota = new JTextPane();
		txtpnNota.setFont(new Font("Tahoma", Font.PLAIN, 25));
		txtpnNota.setText("1\u00BA Nota");
		txtpnNota.setBackground(SystemColor.menu);
		txtpnNota.setBounds(37, 71, 99, 35);
		getContentPane().add(txtpnNota);
		
		JTextPane txtpnNota_2 = new JTextPane();
		txtpnNota_2.setText("2\u00BA Nota");
		txtpnNota_2.setFont(new Font("Tahoma", Font.PLAIN, 25));
		txtpnNota_2.setBackground(SystemColor.menu);
		txtpnNota_2.setBounds(281, 71, 99, 35);
		getContentPane().add(txtpnNota_2);
		
		JTextPane txtpnNDeAulas = new JTextPane();
		txtpnNDeAulas.setText("N\u00BA De Aulas");
		txtpnNDeAulas.setFont(new Font("Tahoma", Font.PLAIN, 25));
		txtpnNDeAulas.setBackground(SystemColor.menu);
		txtpnNDeAulas.setBounds(37, 193, 141, 35);
		getContentPane().add(txtpnNDeAulas);
		
		JTextPane txtpnNDeFaltas = new JTextPane();
		txtpnNDeFaltas.setText("N\u00BA De Aulas Frequentadas");
		txtpnNDeFaltas.setFont(new Font("Tahoma", Font.PLAIN, 25));
		txtpnNDeFaltas.setBackground(SystemColor.menu);
		txtpnNDeFaltas.setBounds(253, 170, 159, 65);
		getContentPane().add(txtpnNDeFaltas);
		
		JTextPane txtpnNome = new JTextPane();
		txtpnNome.setText("Nome");
		txtpnNome.setFont(new Font("Tahoma", Font.PLAIN, 25));
		txtpnNome.setBackground(SystemColor.menu);
		txtpnNome.setBounds(37, 292, 99, 35);
		getContentPane().add(txtpnNome);
		
	}
	public void limpar() {
		textNota1.setText(null);
		textNota2.setText(null);
		textAulas.setText(null);
		textAulasFreq.setText(null);
		textNome.setText(null);
	}
	
	public void cadastrar() {
		try {
		nota1 = Double.parseDouble(textNota1.getText());
		nota2 = Double.parseDouble(textNota2.getText());
		aulas = Double.parseDouble(textAulas.getText());
		aulasfrequentadas = Double.parseDouble(textAulasFreq.getText());
		nome = textNome.getText();
		if(nota1 < 0 || nota2 < 0 || nota1 > 10 || nota2 > 10) {
			JOptionPane.showMessageDialog(null, "As notas devem ser dentro de 0 a 10");
			limpar();
		}
		}catch(NumberFormatException ar) {
			JOptionPane.showMessageDialog(null, "Preencha com números");
			limpar();
		}
	}
	public void exibir() {
		JOptionPane.showMessageDialog(null, "Nome : " + nome + "\n1º Nota : " + nota1 + "\n2º Nota : " + nota2 +
				"\nTotal de Aulas : " + aulas + "\nTotal de Faltas : " + aulasfrequentadas);
	}
	public double calcularmedia() {
		media = nota1 + nota2;
		media= media/2;
		return media;
	}
	public String frequencia() {
		i = aulasfrequentadas * 100;
		if(i == 0 ){
			i = 1;
		}
		u = i / aulas;
		decimalFormat = new DecimalFormat("##,##").format(u);
		return decimalFormat;
	}
	public void verificar() {
		if(media <  4.9 && u < 75) {
			JOptionPane.showMessageDialog(null, "Reprovado");
		}else if(media < 7 && u > 75) {
			JOptionPane.showMessageDialog(null, "Recuperação \nMotivo : Notas");
		}else if(media > 6.9 && u < 75){
			JOptionPane.showMessageDialog(null, "Recuperação \nMotivo : Presença");
		}else {
			JOptionPane.showMessageDialog(null, "Passou de ano");
		}
	}
	public void sair() {
		
		try {
			System.exit(0);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
