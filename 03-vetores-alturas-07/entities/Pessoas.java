package entities;

public class Pessoas {

	private String name;
	private int idade;
	private double altura;
	
	public Pessoas(String name, int idade, double altura) {
		this.name = validadorDeNome(name);
		this.idade = validadorDeIndade(idade);
		this.altura = validadorDeAltura(altura);
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	private static String validadorDeNome(String nome) {
		if(nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Nome invalido para cadastro");
		}
		return nome;
	}
	
	private static int validadorDeIndade(int idade) {
		if(idade < 0) {
			throw new IllegalArgumentException("Idade invalida para cadastro");
		}
		return idade;
	}
	
	private static double validadorDeAltura(double altura) {
		if(altura <= 0.0 || altura >= 3.0) {
			throw new IllegalArgumentException("Altura invalida para cadastro");
		}
		return altura;
	}
	
}
