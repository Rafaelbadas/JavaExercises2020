package ativ1607;

import javax.swing.JOptionPane;

abstract class Animal {
	private String Raça;
	private String Cores;
	private double IMC;
	
	
	public void setRaça(String Raça) {
		this.Raça = Raça;
	}
	public String getRaça() {
		return Raça;
	}
	public void setCores(String Cores) {
		this.Cores = Cores;
	}
	public String getCores() {
		return Cores;
	}
	public void setIMC(double IMC) {
		this.IMC= IMC;
	}
	public double getIMC() {
		return IMC;
	}
	
	public abstract String digiteRaça();
	public abstract void digiteCores(String corGeral,String corOlho);
	public abstract double IMC(double altura, double massa);
	public void ficha() {
		JOptionPane.showMessageDialog(null,"Raça : " + getRaça() + 
		getCores() + 
		"\nIMC : " + (int)getIMC());
		}

}

