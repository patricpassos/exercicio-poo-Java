package entitdades;

import java.util.Collections;
import java.util.List;

public class ListaSoma {

	private final List<Double> listaNumeros;

	public ListaSoma(List<Double> listaNumeros) {
		this.listaNumeros = validadorLista(listaNumeros);
	}

	public List<Double> getListaNumeros() {
		return Collections.unmodifiableList(listaNumeros);
	}

	public double calculoSoma() {
		return listaNumeros.stream().mapToDouble(Double::doubleValue).sum();
	}

	public double calculoMedia() {
		return listaNumeros.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
	}
	
	private static void validadorDeNumerosNegativos(List<Double> listaNumeros) {
		
		for(Double n : listaNumeros) {
			if(n < 0.0) {
				throw new IllegalArgumentException("A lista não permite valores negativos.");
			}
		}
		
		if(listaNumeros.stream().anyMatch(x -> x < 0.0)) {
			throw new IllegalArgumentException("A lista não permite valores negativos.");
		}
		
		listaNumeros.stream()
			.filter(numeros -> numeros < 0.0)
			.findAny()
			.ifPresent(numeroInvalido -> { throw new IllegalArgumentException("A lista não permite valores negativos.");});
	}

	private static List<Double> validadorLista(List<Double> lista) {
		if (lista == null || lista.isEmpty()) {
			throw new IllegalArgumentException("A lista não pode ser nula ou vazia.");
		}

		for (Double num : lista) {
			if (num == null)
				throw new IllegalArgumentException("A lista não pode conter numero nulo.");
		}
		
		validadorDeNumerosNegativos(lista);

		return List.copyOf(lista);
	}

}
