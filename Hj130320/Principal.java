package Hj130320;

import javax.swing.JOptionPane;

public class Principal {
	public static void main(String [] args) {
		Veiculo veiculo = new Veiculo();
		int menu;
		do {
		menu = Integer.parseInt(JOptionPane.showInputDialog("1- Inserir as informações"
				+ "\n2- Mostrar as informações"
				+ "\n0- Sair "));
		switch(menu) {
		case 1:
			veiculo.inserir();
		break;
		case 2:
			veiculo.mostar();
		break;
		case 0:
		break;
		default:
			JOptionPane.showMessageDialog(null, "Opção Invalida");
		}
		}while(menu!=0);

	}
}
