package Hj130320;

import javax.swing.JOptionPane;

public class Veiculo {
	private String nome;
	private double velocidade;
	private String tipo;


public Veiculo(String nome, double velocidade, String tipo) {
	this.nome =nome;
	this.velocidade = velocidade;
	this.tipo = tipo;
}
public Veiculo() {
	this("",0,"");
}

public String getNome() {
	return nome;
}
public void setNome(String nome) {
	this.nome = nome;
}
public double getVelocidade() {
	return velocidade;
}
public void setVelocidade(double velocidade) {
	this.velocidade = velocidade;
}
public String getTipo() {
	return tipo;
}
public void setTipo(String tipo) {
	this.tipo=tipo;
}	

public void inserir() {
	nome = JOptionPane.showInputDialog("Digite seu nome : " );
	velocidade = Double.parseDouble(JOptionPane.showInputDialog("A velocidade andada do veiculo em km"));
	tipo = JOptionPane.showInputDialog("Qual o tipo do veiculo");
}

public void mostar() {
	JOptionPane.showMessageDialog(null,"Seu nome : " + nome +"\nA velocidade andada do veiculo : " + velocidade + "\nO tipo do veiculo : " + tipo);
}



}
