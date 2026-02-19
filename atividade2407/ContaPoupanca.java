package atividade2407;

import javax.swing.JOptionPane;

public class ContaPoupanca extends Conta {
	
	private double reajusteMensal;
	public ContaPoupanca(double saldo, double reajusteMensal) {
		super(saldo);
		this.reajusteMensal = reajusteMensal;
	}
	public double getReajusteMensal() {
		return reajusteMensal;
	}
	public void setReajusteMensal(double reajusteMensal) {
		this.reajusteMensal = reajusteMensal;
	}

	public void atualizarSaldos(double reajuste) {
		this.reajusteMensal = reajuste;
		double i = getSaldo();
		reajuste = reajuste * getSaldo();
		setSaldo(getSaldo() + reajuste);
		JOptionPane.showMessageDialog(null, "Seu saldo anterior : " + i + 
				"\nSeu saldo atual : " + getSaldo() );
	}
	
}