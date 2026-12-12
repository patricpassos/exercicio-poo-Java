package entities;

import java.util.List;

public class AnaliseCobaias {

	private final List<Cobaia> listaCobaias;

	public AnaliseCobaias(List<Cobaia> listaCobaias) {
		this.listaCobaias = validadorLista(listaCobaias);
	}

	public int totalDeCobaias() {
		return listaCobaias.stream().mapToInt(Cobaia::getQuantidade).sum();
	}

	public int totalDeCoelhos() {
		return totalPorCobaia('C');
	}

	public int totalDeRatos() {
		return totalPorCobaia('R');
	}

	public int totalDeSapos() {
		return totalPorCobaia('S');
	}

	public double percentualDeCoelhos() {
		return (totalDeCoelhos() * 100.0 ) / totalDeCobaias();
	}

	public double percentualDeRatos() {
		return (totalDeRatos() * 100.0) / totalDeCobaias();
	}

	public double percentualDeSapos() {
		return (totalDeSapos() * 100.0) / totalDeCobaias();
	}

	//metodo auxiliar privado 
	private int totalPorCobaia(char tipo) {
		return listaCobaias.stream().filter(c -> c.getAnimal() == tipo).mapToInt(Cobaia::getQuantidade).sum();
	}
	
	private static List<Cobaia> validadorLista(List<Cobaia> lista) {
		if (lista == null || lista.isEmpty()) {
			throw new IllegalArgumentException("A lista de cobaias não pode ser nula ou vazia");
		}

		for (Cobaia c : lista) {
			if (c == null) {
				throw new IllegalArgumentException("Não pode conter valores nulos na lista de cobaias");
			}
		}

		return List.copyOf(lista);
	}

}
