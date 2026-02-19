package ex27_28_08;

public class Imc {
	
	private String nome;
	private String resultado;
	private double peso;
	private double altura;
	private double imc;
	
	
	public Imc(String nome, String resultado, double peso, double altura, double imc) {
		super();
		this.nome = nome;
		this.resultado = resultado;
		this.peso = peso;
		this.altura = altura;
		this.imc = imc;
	}
	public Imc() {
		this("","",0.0,0.0,0.0);
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getResultado() {
		return resultado;
	}
	public void setResultado(String resultado) {
		this.resultado = resultado;
	}
	public double getPeso() {
		return peso;
	}
	public void setPeso(double peso) {
		this.peso = peso;
	}
	public double getAltura() {
		return altura;
	}
	public void setAltura(double altura) {
		this.altura = altura;
	}
	public double getImc() {
		return imc;
	}
	public void setImc(double imc) {
		this.imc = imc;
	}
	
}

