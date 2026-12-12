package entities;

public class Cobaia {

	private Integer quantidade;
	private final Character animal;

	public Cobaia(Integer quantidade, Character animal) {
		this.quantidade = validarQuantidade(quantidade);
		this.animal = validarAnimal(animal);
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public Character getAnimal() {
		return animal;
	}

	private static Integer validarQuantidade(Integer quantidade) {
		if (quantidade == null || quantidade <= 0) {
			throw new IllegalArgumentException("O numero de cobaias não pode ser menor ou igual a zero!");
		}
		return quantidade;
	}
	
	private static Character validarAnimal(Character animal) {
		if (animal == null || (animal != 'R' && animal != 'S' && animal != 'C')) {
			throw new IllegalArgumentException("Tipo de cobaia inválido. Use 'C', 'R' ou 'S'.");
		}
		return animal;
	}

}
