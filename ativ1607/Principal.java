package ativ1607;

import javax.swing.JOptionPane;

public class Principal {
	public static void main(String [] args) {
		boolean caopermi1 = false;
		boolean caopermi2 = false;
		boolean caopermi3 = false;
		boolean gatopermi1 = false;
		boolean gatopermi2 = false;
		boolean gatopermi3 = false;
		int menu0;
		int menu1;
		int menu2;
		Cao cao = new Cao();
		Gato gato = new Gato();
		do {
		menu0 = Integer.parseInt(JOptionPane.showInputDialog("Qual o seu animal : "
				+ "\n1- Cachorro"
				+ "\n2- Gato"
				+ "\n0- Sair"));
		switch(menu0) {
		case 1 :
			do {
			menu1 = Integer.parseInt(JOptionPane.showInputDialog("Op��es : "
				+ "\n1- Registrar a ra�a"
				+ "\n2- Registrar as cores"
				+ "\n3- Registrar o imc"
				+ "\n4- Ver ficha (Tudo cadastrado)"
				+ "\n0- Sair"));
			
				switch(menu1) {
				case 1: cao.digiteRaca();
				caopermi1 = true;
				break;
				case 2: cao.digiteCores("","");
				caopermi2 = true;
				break;
				case 3: cao.IMC(0, 0);
				caopermi3 = true;
				break;
				case 4:
					if(caopermi1 == false || caopermi2 ==false|| caopermi3== false) {
						JOptionPane.showMessageDialog(null, "Digite todas as informa��es para"
								+ " ver a ficha.");
					}else {
						cao.ficha();
					}
				break;
				case 0:
				break;
				default:
				JOptionPane.showMessageDialog(null, "Op��o Invalida");
				break;
				}
			}while(menu1 != 0);
		case 2 : 
			do {
			menu2 = Integer.parseInt(JOptionPane.showInputDialog("Opções : "
					+ "\n1- Registrar a raca"
					+ "\n2- Registrar as cores"
					+ "\n3- Registrar o imc"
					+ "\n4- Ver ficha (Tudo cadastrado)"
					+ "\n0- Sair"));
				
					switch(menu2) {
					case 1: gato.digiteRaca();
					gatopermi1 = true; 
					break;
					case 2: gato.digiteCores("","");
					gatopermi2 = true; 
					break;
					case 3: gato.IMC(0, 0);
					gatopermi3 = true; 
					break;
					case 4:
						if(gatopermi1 == false || gatopermi2 ==false|| gatopermi3== false) {
							JOptionPane.showMessageDialog(null, "Digite todas as informa��es para"
									+ " ver a ficha.");
						}else {
							gato.ficha();
						}
					break;
					case 0:
					break;
					default:
					JOptionPane.showMessageDialog(null, "Op��o Invalida");
					break;
					}
				}while(menu2 != 0);
		
		case 0 :
		break;
		default :
		JOptionPane.showMessageDialog(null,"Op��o invalida zueiro");
		break;
		}
		}while(menu0 !=0);
	}
}
