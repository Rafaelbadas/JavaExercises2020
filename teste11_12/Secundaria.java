package teste11_12;

import javax.swing.JOptionPane;

public class Secundaria {

	private  int numero = 1;
	Principal dados = new Principal();

	public int getNumero() {
		return numero;
	}
	
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public void mostrar() {
		if(numero >= 1) {
			dados.setNumerocalculo(dados.getNumerocalculo() + 1);
			JOptionPane.showMessageDialog(null, dados.getNumerocalculo());
		}
	}
}
