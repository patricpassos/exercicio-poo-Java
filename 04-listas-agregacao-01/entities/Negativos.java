package entities;

import java.util.List;
import java.util.stream.Collectors;

public class Negativos {

	private final List<Integer> negativos;

	public Negativos(List<Integer> negativos) {
		this.negativos = validadorLista(negativos);
	}

	public List<Integer> listaDeNegativos() {
		return negativos.stream().filter(x -> x < 0).collect(Collectors.toList());
	}

	public long quantidadeDeNegativos() {
		return negativos.stream().filter(num -> num < 0).count();
	}

	private static List<Integer> validadorLista(List<Integer> numero) {
		if (numero == null || numero.isEmpty()) {
			throw new IllegalArgumentException("A lista de numeros não pode ser nula ou vazia");
		}
		for (Integer num : numero) {
			if (num == null) {
				throw new IllegalArgumentException("A lista não pode conter numero nulo.");
			}
		}
		return numero;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		List<Integer> lista = listaDeNegativos();

		if (lista.isEmpty()) {
			sb.append("Não há valores negativos cadastrado");
		} else {
			sb.append("NUMEROS NEGATIVOS\n");
			for (Integer num : lista) {
				sb.append(num).append("\n");
			}
			sb.append("TOTAL DE NEGATIVOS: ").append(quantidadeDeNegativos());
		}

		return sb.toString();
	}
}
