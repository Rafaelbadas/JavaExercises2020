package treino0910;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import javax.swing.JTextPane;
import java.awt.SystemColor;
import java.text.DecimalFormat;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calculadora0910 extends JFrame {

	private int erros = 0;
	private int acertos = 0;
	private int resultado;
	private JLabel lblAcertos;
	private JLabel lblErros;
	private JPanel contentPane;
	private static JTextField tFResultado;
	private static JLabel lblNumero1;
	private static JLabel lblNumero2;
	private JLabel lblGif;
	private String numacertos;
	private String numerros;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Calculadora0910 frame = new Calculadora0910();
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
	public Calculadora0910() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 556, 520);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		
		JTextPane txtpnTabuada = new JTextPane();
		txtpnTabuada.setFont(new Font("Tahoma", Font.PLAIN, 29));
		txtpnTabuada.setText("Tabuada");
		txtpnTabuada.setBackground(SystemColor.menu);
		txtpnTabuada.setBounds(198, 23, 117, 41);
		contentPane.add(txtpnTabuada);
		
		 lblNumero1 = new JLabel("");
		 lblNumero1.setFont(new Font("Tahoma", Font.PLAIN, 27));
		 lblNumero1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNumero1.setBounds(49, 91, 109, 68);
		lblNumero1.setBorder(new LineBorder(Color.BLACK,1));
		contentPane.add(lblNumero1);
		
		JTextPane txtpnX = new JTextPane();
		txtpnX.setText("X");
		txtpnX.setFont(new Font("Tahoma", Font.PLAIN, 29));
		txtpnX.setBackground(SystemColor.menu);
		txtpnX.setBounds(168, 104, 24, 41);
		contentPane.add(txtpnX);
		
		 lblNumero2 = new JLabel("");
		 lblNumero2.setFont(new Font("Tahoma", Font.PLAIN, 27));
		 lblNumero2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNumero2.setBorder(new LineBorder(Color.BLACK,1));
		lblNumero2.setBounds(198, 91, 109, 68);
		contentPane.add(lblNumero2);
		
		JTextPane txtpnX_1 = new JTextPane();
		txtpnX_1.setText("=");
		txtpnX_1.setFont(new Font("Tahoma", Font.PLAIN, 29));
		txtpnX_1.setBackground(SystemColor.menu);
		txtpnX_1.setBounds(346, 104, 24, 41);
		contentPane.add(txtpnX_1);
		
		tFResultado = new JTextField();
		tFResultado.setFont(new Font("Tahoma", Font.PLAIN, 27));
		tFResultado.setHorizontalAlignment(SwingConstants.CENTER);
		tFResultado.setBounds(392, 91, 109, 68);
		contentPane.add(tFResultado);
		tFResultado.setColumns(10);
		
		JButton btnNewButton = new JButton("Sair");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			sair();
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 21));
		btnNewButton.setBounds(35, 193, 117, 52);
		contentPane.add(btnNewButton);
		
		JButton btnOk = new JButton("OK");
		btnOk.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			ok();
			}
		});
		btnOk.setFont(new Font("Tahoma", Font.PLAIN, 21));
		btnOk.setBounds(162, 193, 117, 52);
		contentPane.add(btnOk);
		
		JButton btnNoSei = new JButton("N\u00E3o Sei");
		btnNoSei.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			nsei();
			}
		});
		btnNoSei.setFont(new Font("Tahoma", Font.PLAIN, 21));
		btnNoSei.setBounds(289, 193, 117, 52);
		contentPane.add(btnNoSei);
		
		JButton btnZerar = new JButton("Zerar");
		btnZerar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			zerar();
			}
		});
		btnZerar.setFont(new Font("Tahoma", Font.PLAIN, 21));
		btnZerar.setBounds(413, 193, 117, 52);
		contentPane.add(btnZerar);
		
		JTextPane txtpnAcertos = new JTextPane();
		txtpnAcertos.setText("Acertos:");
		txtpnAcertos.setFont(new Font("Tahoma", Font.PLAIN, 12));
		txtpnAcertos.setBackground(SystemColor.menu);
		txtpnAcertos.setBounds(49, 282, 53, 27);
		contentPane.add(txtpnAcertos);
		
		lblAcertos = new JLabel("");
		lblAcertos.setFont(new Font("Tahoma", Font.PLAIN, 27));
		lblAcertos.setHorizontalAlignment(SwingConstants.CENTER);
		lblAcertos.setBorder(new LineBorder(Color.BLACK,1));
		lblAcertos.setBounds(22, 313, 109, 68);
		contentPane.add(lblAcertos);
		
		lblErros = new JLabel("");
		lblErros.setFont(new Font("Tahoma", Font.PLAIN, 27));
		lblErros.setHorizontalAlignment(SwingConstants.CENTER);
		lblErros.setBorder(new LineBorder(Color.BLACK,1));
		lblErros.setBounds(403, 313, 109, 68);
		contentPane.add(lblErros);
		
		JTextPane txtpnErros = new JTextPane();
		txtpnErros.setText("Erros:");
		txtpnErros.setFont(new Font("Tahoma", Font.PLAIN, 12));
		txtpnErros.setBackground(SystemColor.menu);
		txtpnErros.setBounds(430, 282, 53, 27);
		contentPane.add(txtpnErros);
		
		lblGif= new JLabel("New label");
		lblGif.setIcon(new ImageIcon(Calculadora0910.class.getResource("/treino0910/cor.gif")));
		lblGif.setBounds(162, 302, 214, 148);
		contentPane.add(lblGif);
	
		iniciar();
		formatacao();
	    }
	public void formatacao() {
        UIManager.put("OptionPane.messageFont", new FontUIResource(new Font("ARIAL", Font.PLAIN, 25)));
        UIManager.put("OptionPane.messageForeground", Color.blue);
        UIManager.put("OptionPane.buttonFont", new FontUIResource(new Font("ARIAL", Font.PLAIN, 15)));
        UIManager.put("OptionPane.background", Color.orange);
        UIManager.put("Panel.background", Color.yellow);
	}
	
	private static void iniciar() {
        lblNumero1.setText(String.valueOf((int)(Math.random()*7) + 4)); // 0 a 6 = 4 a 10
        lblNumero2.setText(String.valueOf((int)(Math.random()*7) + 4));
        tFResultado.requestFocus();
    }

	public void sair() {
		System.exit(0);
	}
	
	public void zerar() {
		lblNumero1.setText(null);
		lblNumero2.setText(null);
		tFResultado.setText(null);
		lblAcertos.setText(null);
		lblErros.setText(null);
		erros = 0;
		acertos = 0;
		lblGif.setIcon(new ImageIcon(Calculadora0910.class.getResource("/treino0910/cor.gif")));
		iniciar();
		
	}
	public void nsei() {
		erros++;
		iniciar();
		numerros = new DecimalFormat("##").format(erros);
		lblErros.setText(numerros);
		lblGif.setIcon(new ImageIcon(Calculadora0910.class.getResource("/treino0910/tristeza.gif")));
	}
	
	public void ok() {
		try {
		resultado = Integer.parseInt(lblNumero1.getText()) * Integer.parseInt(lblNumero2.getText());
		int numdigit = Integer.parseInt(tFResultado.getText());
		if(numdigit == resultado) {
			acertos++;
			numacertos = new DecimalFormat("#").format(acertos);
			lblAcertos.setText(numacertos);
			lblGif.setIcon(new ImageIcon(Calculadora0910.class.getResource("/treino0910/felicidade.gif")));
		}else {
			erros++;
			numerros = new DecimalFormat("##").format(erros);
			lblErros.setText(numerros);
			lblGif.setIcon(new ImageIcon(Calculadora0910.class.getResource("/treino0910/tristeza.gif")));
		}
		iniciar();
		}catch(NumberFormatException ar) {
			JOptionPane.showMessageDialog(null, "Digite um numero");
		}
	}
}
