package entities;

public class Cadastro {

	private final Integer id;
	private final String nome;
	private final Character genero;
	private Double peso;
	private Double altura;

	public Cadastro(Integer id, String nome, Character genero, Double altura, Double peso) {
		this.id = validadorId(id);
		this.nome = validadorNome(nome);
		this.genero = validadorGenero(genero);
		this.peso = validadorPesoAltura(peso);
		this.altura = validadorPesoAltura(altura);
	}

	public Double getPeso() {
		return peso;
	}

	public void setPeso(Double peso) {
		this.peso = validadorPesoAltura(peso);
	}

	public Double getAltura() {
		return altura;
	}

	public void setAltura(Double altura) {
		this.altura = validadorPesoAltura(altura);
	}

	public Integer getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}

	public Character getGenero() {
		return genero;
	}
	
	public double calculoImc() {
		return peso / Math.pow(altura, 2.0); 
	}
	
	public String classificacaoImc() {
		double imc = calculoImc();
		return switch (Double.valueOf(imc)) {
					case Double m when m < 18.5 -> "Abaixo do peso";
					case Double m when m < 24.9 -> "Peso normal";
					case Double m when m < 29.9 -> "Sobrepeso";
					case Double m when m < 34.9 -> "Obesidade grau 1";
					case Double m when m < 39.9 -> "Obesidade grau 2";
					default -> "Obesidade grau 3";
		};
	}

	private static Integer validadorId(Integer id) {
		if (id == null || id < 0) {
			throw new IllegalArgumentException("O ID não pode ser negativo.");
		}
		return id;
	}

	private static String validadorNome(String nome) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("O NOME não pode ser nulo.");
		}
		return nome.trim();
	}

	private static Character validadorGenero(Character genero) {
		if (genero == null || genero != 'M' && genero != 'F') {
			throw new IllegalArgumentException("O GENERO deve ser 'M' ou 'F'.");
		}
		return genero;
	}

	private static Double validadorPesoAltura(Double medida) {
		if (medida == null || medida <= 0.0) {
			throw new IllegalArgumentException("As MEDIDAS não podem ser negativas ou nula.");
		}
		return medida;
	}
	
	@Override
	public String toString() {
		return String.format("ID: %d | Nome: %s | Gênero: %c | IMC: %.2f | Classificação: %s", id, nome, genero, calculoImc(), classificacaoImc());
	}

}
