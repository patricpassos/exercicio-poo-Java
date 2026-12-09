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
		if (genero != 'M' || genero != 'F') {
			throw new IllegalArgumentException("O GENERO não pode ser nulo.");
		}
		return genero;
	}

	private static Double validadorPesoAltura(Double medida) {
		if (medida == null || medida <= 0.0) {
			throw new IllegalArgumentException("As MEDIDAS não podem ser negativas ou nula.");
		}
		return medida;
	}

}
