package entities;

public class Pessoa {

	private String nome;
	private int idade;
	private double altura;
	
	public Pessoa(String nome, int idade, double altura) {
		this.nome = validadorDeNome(nome);
		this.idade = validadorDeIdade(idade);
		this.altura = validadorDeAltura(altura);
	}
	
	public String getNome() {
		return nome;
	}

	public int getIdade() {
		return idade;
	}

	public double getAltura() {
		return altura;
	}

	private static String validadorDeNome(String nome) {
		if(nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Nome invalido para cadastro.");
		}
		return nome;
	}
	
	private static int validadorDeIdade(int idade) {
		if(idade < 0) {
			throw new IllegalArgumentException("Idade invalida para cadastro.");
		}
		return idade;
	}
	
	private static double validadorDeAltura(double altura) {
		if(altura <= 0.0 || altura >= 3.0) {
			throw new IllegalArgumentException("Altura invalida para cadastro.");
		}
		return altura;
	}
	
}
