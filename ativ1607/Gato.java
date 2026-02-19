package ativ1607;

import javax.swing.JOptionPane;

public class Gato extends Animal {

	@Override
	public String digiteRaça() {
		setRaça(JOptionPane.showInputDialog("Digite a raça de seu gato"));
		return getRaça();
	}
	@Override
	public void digiteCores(String corGeral, String corOlho) {
		corGeral = JOptionPane.showInputDialog("Digite a cor de seu gato: " );
		corOlho = JOptionPane.showInputDialog("Digite a cor do olho de seu gato : " );
		setCores("\nCor do seu gato : " + corGeral +  "\nCor do olho de seu gato : "
				+ corOlho);
	}
	@Override
	public double IMC(double altura, double massa) {
		altura = Double.parseDouble(JOptionPane.showInputDialog("Digite a altura de seu "
				+ "gato"));
		altura = altura * altura;
		if(altura < 1) {
			altura = altura * 10;
		}
		massa = Integer.parseInt(JOptionPane.showInputDialog("Digite a massa de seu gato")); 
		setIMC(massa/ altura);
		return getIMC();
	}
}
