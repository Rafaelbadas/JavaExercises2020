package teste11_12;

import javax.swing.JOptionPane;

public class Principal {
	
	int numerocalculo;
	
	public Principal(int numerocalculo) {
		super();
		this.numerocalculo = numerocalculo;
	}
	
	public Principal() {
		this(0);
	}
	public static void main(String [] args) {
		Secundaria novo = new Secundaria();
		Calculos delicia = new Calculos();
		int panelinha;
		panelinha = Integer.parseInt(JOptionPane.showInputDialog("Digite o numero"));
		if(panelinha == 1) {
			JOptionPane.showMessageDialog(null, novo.getNumero());
			delicia.calcular();
			novo.mostrar();
		}
	}
	public int getNumerocalculo() {
		return numerocalculo;
	}
	public void setNumerocalculo(int numerocalculo) {
		this.numerocalculo = numerocalculo;
	}
}
