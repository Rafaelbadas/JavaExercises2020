package teste11_12;

import javax.swing.JOptionPane;

public class Calculos {
	
	Principal dados = new Principal();
	public void calcular() {
		dados.setNumerocalculo(2 * 2);
		JOptionPane.showMessageDialog(null, dados.getNumerocalculo());
	}
}
