package atividade2407;

import javax.swing.JOptionPane;

public class Movimentacao {
	public static void main(String [] args) {
		int menu0;
		int menu1;
		int menu2;
		ContaCorrente cc1 = new ContaCorrente(500, 1000);
		ContaPoupanca cp1 = new ContaPoupanca(5000, 0.01);
		do {
			
		menu0 = Integer.parseInt(JOptionPane.showInputDialog("1- Conta Corrente"
				+ "\n2- Poupança"
				+ "\n0- Sair"));
		switch(menu0) {
		case 1:

		do {
	
		menu1 = Integer.parseInt(JOptionPane.showInputDialog("1- Depositar"
				+ "\n2- Sacar"
				+ "\n3- Consultar saldo"
				+ "\n4- Reajustar saldo"
				+ "\n0- Sair"));
			switch(menu1) {
			case 1:
				cc1.creditar(Double.parseDouble(JOptionPane.showInputDialog("Digite o valor a creditar")));
				break;
			case 2:
				cc1.debitar(Double.parseDouble(JOptionPane.showInputDialog("Digite o valor a sacar : ")));
			
				break;
			case 3:
				JOptionPane.showMessageDialog(null, "Seu saldo atual : " + cc1.getSaldo()+ 
						"\nLimite especial : "  + cc1.getLimiteEspecial());
				break;
			case 4:
				cc1.atualizarSaldos();
				break;
			case 0:
				break;
			default:
				JOptionPane.showMessageDialog(null, "Opção Invalida");	
				break;	
			}
			}while(menu1 != 0);
		case 2:
		do {
			menu2 = Integer.parseInt(JOptionPane.showInputDialog("1- Depositar"
					+ "\n2- Sacar"
					+ "\n3- Consultar saldo"
					+ "\n4- Reajustar saldo"
					+ "\n0- Sair"));
			switch(menu2) {
			case 1:
				cp1.creditar(Double.parseDouble(JOptionPane.showInputDialog("Digite o valor a creditar")));
				break;
			case 2:
				cp1.debitar(Double.parseDouble(JOptionPane.showInputDialog("Digite o valor a sacar")));
				break;
			case 3:
				JOptionPane.showMessageDialog(null, "Seu saldo atual : " + cp1.getSaldo() );
				break;
			case 4:
				cp1.atualizarSaldos(0.01);
				break;
			case 0:
				break;
			default:
				JOptionPane.showMessageDialog(null, "Opção Invalida");	
				break;
			}
		}while(menu2 != 0);
		case 0:
			break;
		default:
		JOptionPane.showMessageDialog(null, "Opção Invalida");	
			}
		}while(menu0 != 0);
	}
}
