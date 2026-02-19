package atividade2407;

import javax.swing.JOptionPane;

public class Conta {
	private double saldo;
	private double i;
	private double y;
	public Conta(double saldo) {
		this.saldo = saldo;
	}
	
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	
	public void creditar(double valor) {
		
		saldo = saldo + valor;
	}
	public void debitar(double valor) {
		
		if(valor > saldo) {
			JOptionPane.showMessageDialog(null, "Saldo Insuficiente");
		}else {
			saldo = saldo - valor;	
		}
	}
	public void atualizarSaldos() {
		i = saldo;
		if(saldo < 0) {
			y = 0.08 * saldo;
			saldo = saldo + y;
		}else {
		}
		JOptionPane.showMessageDialog(null, "Seu saldo anterior : " + i + "\nSeu saldo atual : "
				+ saldo);
	}
}

















