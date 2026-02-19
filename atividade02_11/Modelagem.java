package atividade02_11;


import javax.swing.JPanel;

public class Modelagem {
	
	private String nome;
	private double salario;
	private double horas50;
	private double horas100;
	private double salariohora;
	private double INSS;
	private double grati;
	private double impore;
	private double salliqu;


	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getSalario() {
		return salario;
	}
	
	public void setSalario(double salario) {
		this.salario = salario;
	}
	
	public double getHoras50() {
		return horas50;
	}
	
	public void setHoras50(double horas50) {
		this.horas50 = horas50;
	}
	
	public double getHoras100() {
		return horas100;
	}
	
	public void setHoras100(double horas100) {
		this.horas100 = horas100;
	}
	
	public double getSalHora() {
		return salariohora;
	}
	
	public void setSalHora(double salariohora) {
		this.salariohora = salariohora;
	}
	
	
	public double getINSS() {
		return INSS;
	}
	
	public void setINSS(double INSS) {
		this.INSS = INSS;
	}
	
	public double getGratificacao() {
		return grati;
	}
	
	public void setGratificacao(double grati) {
		this.grati = grati;
	}
	
	public double getImpostoRenda() {
		return impore;
	}
	
	public void setImpostoRenda(double impore) {
		this.impore = impore;
	}
	
	public double getSalLiquido() {
		return salliqu;
	}
	
	public void setSalLiquido(double salliqu) {
		this.salliqu = salliqu;
	}
	
	
	public double CalcuINSS() {
		if(salario <= 1045.0) {
			INSS = salario * 0.075;
		}else if(salario <= 2089.60) {
			INSS = salario * 0.09;
		}else if(salario <= 3134.40) {
			INSS = salario * 0.12;
		}else if(salario <= 6101.06) {
			INSS = salario * 0.14;
		}
		INSS = Math.round(INSS);
		return INSS;
	}
	
	public double CalcuImpoRenda() {
		if(salario <= 1903.08) {
			impore = 0;
		}else if(salario <= 2826.65) {
			impore = salario * 0.075;
		}else if(salario <= 3751.05) {
			impore = salario * 0.15;
		}else if(salario <= 4664.68) {
			impore = salario * 0.225;
		}else {
			impore = salario * 0.275;
		}
		impore = Math.round(impore);
		return impore;
	}
	
	public double CalcuSalHora() {
		salariohora = salario / 220;
		salariohora = Math.round(salariohora);
		return salariohora;
	}
	
	public double CalcuHoraExtra() {
		horas50 = horas50 * (salariohora + (salariohora * 0.50));
		horas100 = horas100 * (salariohora + (salariohora * 1));
		return horas100;
	}
	
	public double CalcuGratificacao() {
		if(salario <= 3000.0) {
			grati =  salario * 0.15;
		}else if(salario <=4000.0) {
			grati = salario * 0.10;
		}else {
			grati = salario * 0.5;
		}
		grati = Math.round(grati);
		return grati;
	}
	
	public double CalcuLiquido() {
		salliqu = salario + horas50 + horas100 - INSS + grati - impore;
		return salliqu;
	}
	
}
