package ativ1607;

import javax.swing.JOptionPane;

public class Cão extends  Animal {
	
	@Override
	public String digiteRaça() {
		setRaça(JOptionPane.showInputDialog("Digite a raça de seu Cão"));
		return getRaça();
	}
	@Override
	public void digiteCores(String corGeral, String corOlho) {
		corGeral = JOptionPane.showInputDialog("Digite a cor de seu cachorro : " );
		corOlho = JOptionPane.showInputDialog("Digite a cor do olho de seu cachorro : " );
		setCores("\nCor do seu cachorro : " + corGeral +  "\nCor do olho de seu cachorro : "
				+ corOlho);
	}
	@Override
	public double IMC(double altura, double massa) {
		altura = Double.parseDouble(JOptionPane.showInputDialog("Digite a altura de seu "
				+ "cachorro"));
		altura = altura * altura;
		if(altura < 1) {
			altura = altura * 10;
		}
		massa = Integer.parseInt(JOptionPane.showInputDialog("Digite a massa de seu cachorro em kg")); 
		setIMC(massa/ altura);
		return getIMC();
	}
}
