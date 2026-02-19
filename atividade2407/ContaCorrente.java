package atividade2407;

import javax.swing.JOptionPane;

public class ContaCorrente extends Conta {
	private double y;
	private double limiteEspecial;
	public ContaCorrente(double saldo, double limiteEspecial) {
		super(saldo);
		this.limiteEspecial = limiteEspecial;
	}
	public double getLimiteEspecial() {
		return limiteEspecial;
	}
	public void setLimiteEspecial(double limiteEspecial) {
		this.limiteEspecial = limiteEspecial;
	}
	@Override
	public void creditar(double valor) {
		if(getSaldo() <= 0 || limiteEspecial <= 1000) {
			limiteEspecial = limiteEspecial + valor;
			if(limiteEspecial >1000) {
			y = limiteEspecial - 1000;
			}
			setSaldo(getSaldo() + y);
			limiteEspecial = limiteEspecial - y;
		}else if(getSaldo()<= 0 || limiteEspecial >= 1000) {
			if(limiteEspecial >1000) {
			y = limiteEspecial - 1000;
			for(int i = 0 ; i >=y; i++) {
				limiteEspecial--;
				}
			}
			setSaldo(getSaldo() + valor);
		}else {
			setSaldo(getSaldo() + valor);
		}
	}
	
	@Override
	public void debitar(double valor) {
		if(valor > getSaldo()) {
			y = getSaldo();
			JOptionPane.showMessageDialog(null, "Saldo insuficiente, verificando Limite...");
			setSaldo(getSaldo() - valor);
			valor = valor - y;
			if(getSaldo()<=0) {
			if(valor >= limiteEspecial) {
				setSaldo(0);
				valor = valor - limiteEspecial;
				JOptionPane.showMessageDialog(null, "Limite especial zerado");
				setSaldo(getSaldo() - valor);
				limiteEspecial = 0;
			}else {
				JOptionPane.showMessageDialog(null, "Debito liberado pelo limite especial");
				if(valor < limiteEspecial) {
				setSaldo(0);
				limiteEspecial = limiteEspecial - valor;
				}
				}
			}
		}else {
		setSaldo(getSaldo() - valor);
		JOptionPane.showMessageDialog(null, "Saldo atual : " + getSaldo());
		}
	}
}
