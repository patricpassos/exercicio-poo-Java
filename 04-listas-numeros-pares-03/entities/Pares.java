package entities;

import java.util.List;
import java.util.stream.Collectors;

public class Pares {

	private final List<Integer> listaNumeros;

	public Pares(List<Integer> listaNumeros) {
		this.listaNumeros = validadoLista(listaNumeros);
	}

	public List<Integer> listaDeNumerosPares() {
		return listaNumeros.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
	}

	public long quantidadeDeNumerosPares() {
		return listaNumeros.stream().filter(n -> n % 2 == 0).mapToInt(x -> x.intValue()).count();
	}

	private static List<Integer> validadoLista(List<Integer> lista) {
		if (lista == null || lista.isEmpty()) {
			throw new IllegalArgumentException("A lista não pode ser nula ou vazia");
		}

		for (Integer numeros : lista) {
			if (numeros == null) {
				throw new IllegalArgumentException("A lista não pode conter numero nulo.");
			}
		}

		return lista;
	}

}
