package atividade02_10;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.JTextPane;
import java.awt.SystemColor;
import java.awt.Font;
import java.awt.Label;

import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.awt.event.ActionEvent;

public class Baguidificil extends JFrame {

	private JRadioButton rdbtnNum1;
	private JRadioButton rdbtnNum2;
	private JRadioButton rdbtnNum3;
	private JRadioButton rdbtnNum4;
	private JRadioButton rdbtnNum5;
	private JRadioButton rdbtnNum6;
	private JRadioButton rdbtnNum7;
	private JRadioButton rdbtnNum8;
	private JRadioButton rdbtnNum9;
	
	private boolean first = true;
	private String DecimalFormat;
	private double numero;
	private double numero2;
	private boolean multiplicacao = false;
	private boolean divisao = false;
	private boolean adicao = false;
	private boolean subtracao = false;
	private double total;
	
	private JRadioButton rdbtnSubtrao;
	private JRadioButton rdbtnAdio;
	private JRadioButton rdbtnDiviso;
	private JRadioButton rdbtnMultiplicacao;
	private JLabel resultado;
	private JPanel contentPane;
	private JTextField textNumero;
	private JTextPane txtpnEscolherOpe;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private final ButtonGroup buttonGroup_1 = new ButtonGroup();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Baguidificil frame = new Baguidificil();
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
	public Baguidificil() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 649);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			limpar();
			}
		});
		btnLimpar.setBounds(272, 477, 145, 29);
		contentPane.add(btnLimpar);
		
		
		JButton btnEncerrar = new JButton("Encerrar");
		btnEncerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			sair();
			}
		});
		btnEncerrar.setBounds(272, 517, 145, 32);
		contentPane.add(btnEncerrar);
		
		resultado = new JLabel("");
		resultado.setBorder(new LineBorder(Color.BLACK,1));
		resultado.setBounds(41, 477, 174, 72);
		contentPane.add(resultado);
		
		
		        
		        textNumero = new JTextField();
		        textNumero.setBounds(292, 28, 154, 48);
		        contentPane.add(textNumero);
		        textNumero.setColumns(10);
		        
		        JTextPane txtpnDigiteUmNmero = new JTextPane();
		        txtpnDigiteUmNmero.setBackground(SystemColor.menu);
		        txtpnDigiteUmNmero.setFont(new Font("Tahoma", Font.PLAIN, 27));
		        txtpnDigiteUmNmero.setText("Digite um n\u00FAmero:");
		        txtpnDigiteUmNmero.setBounds(41, 28, 231, 39);
		        contentPane.add(txtpnDigiteUmNmero);
		        
		        JTextPane txtpnResultado = new JTextPane();
		        txtpnResultado.setText("Resultado:");
		        txtpnResultado.setFont(new Font("Tahoma", Font.PLAIN, 12));
		        txtpnResultado.setBackground(SystemColor.menu);
		        txtpnResultado.setBounds(30, 449, 64, 25);
		        contentPane.add(txtpnResultado);
		        
		        JTextPane txtpnEscolherNum = new JTextPane();
		        txtpnEscolherNum.setText("Escolha um n\u00FAmero:");
		        txtpnEscolherNum.setFont(new Font("Tahoma", Font.PLAIN, 12));
		        txtpnEscolherNum.setBackground(SystemColor.menu);
		        txtpnEscolherNum.setBounds(20, 226, 118, 25);
		        contentPane.add(txtpnEscolherNum);
		        
		        txtpnEscolherOpe = new JTextPane();
		        txtpnEscolherOpe.setText("Escolha uma opera\u00E7\u00E3o:");
		        txtpnEscolherOpe.setFont(new Font("Tahoma", Font.PLAIN, 12));
		        txtpnEscolherOpe.setBackground(SystemColor.menu);
		        txtpnEscolherOpe.setBounds(20, 94, 132, 25);
		        contentPane.add(txtpnEscolherOpe);
		        
		        rdbtnDiviso = new JRadioButton("Divis\u00E3o");
		        rdbtnDiviso.addActionListener(new ActionListener() {
		        	public void actionPerformed(ActionEvent e) {
		    			operacao();
						cadastrar();
						if(buttonGroup_1.getSelection() == null) {
						}else {
						calculo();
						resultado.setText(DecimalFormat);
						}
		        	}
		        });
		        buttonGroup.add(rdbtnDiviso);
		        rdbtnDiviso.setBounds(272, 126, 109, 23);
		        contentPane.add(rdbtnDiviso);
		        
		        rdbtnMultiplicacao = new JRadioButton("Multiplica\u00E7\u00E3o");
		        rdbtnMultiplicacao.addActionListener(new ActionListener() {
		        	public void actionPerformed(ActionEvent e) {
		    			operacao();
						cadastrar();
						if(buttonGroup_1.getSelection() == null) { 
						}else {
						calculo();
						resultado.setText(DecimalFormat);
						}
		        	}
		        });
		        buttonGroup.add(rdbtnMultiplicacao);
		        rdbtnMultiplicacao.setBounds(106, 126, 109, 23);
		        contentPane.add(rdbtnMultiplicacao);
		        
		        rdbtnAdio = new JRadioButton("Adi\u00E7\u00E3o");
		        rdbtnAdio.addActionListener(new ActionListener() {
		        	public void actionPerformed(ActionEvent e) {
		    			operacao();
						cadastrar();
						if(buttonGroup_1.getSelection() == null) {
						}else {
						calculo();
						resultado.setText(DecimalFormat);
						}
		        	}
		        });
		        buttonGroup.add(rdbtnAdio);
		        rdbtnAdio.setBounds(106, 179, 109, 23);
		        contentPane.add(rdbtnAdio);
		        
		        rdbtnSubtrao = new JRadioButton("Subtra\u00E7\u00E3o");
		        rdbtnSubtrao.addActionListener(new ActionListener() {
		        	public void actionPerformed(ActionEvent e) {
		    			operacao();
						cadastrar();
						if(buttonGroup_1.getSelection() == null) {
						}else {
						calculo();
						resultado.setText(DecimalFormat);
						}
		        	}
		        });
		        buttonGroup.add(rdbtnSubtrao);
		        rdbtnSubtrao.setBounds(272, 179, 109, 23);
		        contentPane.add(rdbtnSubtrao);
		       
		        rdbtnNum1 = new JRadioButton("1");
		        rdbtnNum1.addActionListener(new ActionListener() {
		        	public void actionPerformed(ActionEvent e) {
		        		numero();
						cadastrar();
						if(buttonGroup.getSelection() == null) {
						}else {
						calculo();
						resultado.setText(DecimalFormat);
						}
		        	}
		        });
		        buttonGroup_1.add(rdbtnNum1);
		        rdbtnNum1.setBounds(51, 265, 109, 23);
		        contentPane.add(rdbtnNum1);
		      
		       rdbtnNum4 = new JRadioButton("4");
		       rdbtnNum4.addActionListener(new ActionListener() {
		       	public void actionPerformed(ActionEvent e) {
		       		numero();
					cadastrar();
					if(buttonGroup.getSelection() == null) {
					}else {
					calculo();
					resultado.setText(DecimalFormat);
					}
		       	}
		       });
		       buttonGroup_1.add(rdbtnNum4);
		       rdbtnNum4.setBounds(179, 265, 109, 23);
		       contentPane.add(rdbtnNum4);
		     
		      rdbtnNum7 = new JRadioButton("7");
		      rdbtnNum7.addActionListener(new ActionListener() {
		      	public void actionPerformed(ActionEvent e) {
		      		numero();
					cadastrar();
					if(buttonGroup.getSelection() == null) {
					}else {
					calculo();
					resultado.setText(DecimalFormat);
					}
		      	}
		      });
		      buttonGroup_1.add(rdbtnNum7);
		      rdbtnNum7.setBounds(308, 265, 109, 23);
		      contentPane.add(rdbtnNum7);
		    
		     rdbtnNum2 = new JRadioButton("2");
		     rdbtnNum2.addActionListener(new ActionListener() {
		     	public void actionPerformed(ActionEvent e) {
		     		numero();
					cadastrar();
					if(buttonGroup.getSelection() == null) {
					}else {
					calculo();
					resultado.setText(DecimalFormat);
					}
		     	}
		     });
		     buttonGroup_1.add(rdbtnNum2);
		     rdbtnNum2.setBounds(51, 318, 109, 23);
		     contentPane.add(rdbtnNum2);
		   
		    rdbtnNum5 = new JRadioButton("5");
		    rdbtnNum5.addActionListener(new ActionListener() {
		    	public void actionPerformed(ActionEvent e) {
		    		numero();
					cadastrar();
					if(buttonGroup.getSelection() == null) {
					}else {
					calculo();
					resultado.setText(DecimalFormat);
					}
		    	}
		    });
		    buttonGroup_1.add(rdbtnNum5);
		    rdbtnNum5.setBounds(179, 318, 109, 23);
		    contentPane.add(rdbtnNum5);
		  
		   rdbtnNum8 = new JRadioButton("8");
		   rdbtnNum8.addActionListener(new ActionListener() {
		   	public void actionPerformed(ActionEvent e) {
		   		numero();
				cadastrar();
				if(buttonGroup.getSelection() == null) {
				}else {
				calculo();
				resultado.setText(DecimalFormat);
				}
		   	}
		   });
		   buttonGroup_1.add(rdbtnNum8);
		   rdbtnNum8.setBounds(308, 318, 109, 23);
		   contentPane.add(rdbtnNum8);
		 
		  rdbtnNum6 = new JRadioButton("6");
		  rdbtnNum6.addActionListener(new ActionListener() {
		  	public void actionPerformed(ActionEvent e) {
		  		numero();
				cadastrar();
				if(buttonGroup.getSelection() == null) {
				}else {
				calculo();
				resultado.setText(DecimalFormat);
				}
		  	}
		  });
		  buttonGroup_1.add(rdbtnNum6);
		  rdbtnNum6.setBounds(179, 372, 109, 23);
		  contentPane.add(rdbtnNum6);
		
		 rdbtnNum3 = new JRadioButton("3");
		 rdbtnNum3.addActionListener(new ActionListener() {
		 	public void actionPerformed(ActionEvent e) {
		 		numero();
				cadastrar();
				if(buttonGroup.getSelection() == null) {
				}else {
				calculo();
				resultado.setText(DecimalFormat);
				}
		 	}
		 });
		 buttonGroup_1.add(rdbtnNum3);
		 rdbtnNum3.setBounds(51, 372, 109, 23);
		 contentPane.add(rdbtnNum3);
		

		 rdbtnNum9 = new JRadioButton("9");
		 rdbtnNum9.addActionListener(new ActionListener() {
		 	public void actionPerformed(ActionEvent e) {
		 		numero();
				if(buttonGroup.getSelection() == null) {
				}else {
				cadastrar();
				calculo();
				resultado.setText(DecimalFormat);
				}
		 	}
		 });
		buttonGroup_1.add(rdbtnNum9);
		rdbtnNum9.setBounds(308, 372, 109, 23);
		contentPane.add(rdbtnNum9);
		


	}
	
	public void sair() {
		System.exit(0);
	}
	public void limpar() {
		resultado.setText(null);
		textNumero.setText(null);
		resultado.setText(null);
		buttonGroup.clearSelection();
		buttonGroup_1.clearSelection();
	}
	public void operacao() {
		if(rdbtnMultiplicacao.isSelected()== true) {
			multiplicacao = true;
			divisao = false;
			adicao = false;
			subtracao = false;
		}else if(rdbtnDiviso.isSelected()== true) {
			divisao = true;
			multiplicacao = false;
			adicao = false;
			subtracao = false;
		}else if(rdbtnAdio.isSelected()== true) {
			adicao = true;
			divisao = false;
			multiplicacao = false;
			subtracao = false;
		}else if(rdbtnSubtrao.isSelected()== true) {
			subtracao = true;
			divisao = false;
			adicao = false;
			multiplicacao = false;
		}
		
	}
	
	public void numero() {
		if(rdbtnNum1.isSelected() == true) {
			numero2 = 1;
		}else if(rdbtnNum2.isSelected() == true) {
			numero2 = 2;
		}else if(rdbtnNum3.isSelected() == true) {
			numero2 = 3;
		}else if(rdbtnNum4.isSelected() == true) {
			numero2 = 4;
		}else if(rdbtnNum5.isSelected() == true) {
			numero2 = 5;
		}else if(rdbtnNum6.isSelected() == true) {
			numero2 = 6;
		}else if(rdbtnNum7.isSelected() == true) {
			numero2 = 7;
		}else if(rdbtnNum8.isSelected() == true) {
			numero2 = 8;
		}else if(rdbtnNum9.isSelected() == true) {
			numero2 = 9;
		}
	}

	
	public void cadastrar() {
        try {
        numero = Double.parseDouble(textNumero.getText());
        }catch(NumberFormatException e) {
        	JOptionPane.showMessageDialog(null, "Digite um número");
        }
	}
	
	
	public String calculo() {
		if(multiplicacao == true) {
			total = numero * numero2;
		}else if(divisao == true) {
			total = numero / numero2;
		}else if(adicao == true) {
			total = numero + numero2;
		}else if(subtracao == true) {
			total = numero - numero2;
		}
		DecimalFormat = new DecimalFormat("##.#").format(total);
		return DecimalFormat;
	}
}
