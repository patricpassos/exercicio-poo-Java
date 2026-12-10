package entities;

import java.util.Collections;
import java.util.List;

public class Analise {

	private final List<Cadastro> pessoas;

	public Analise(List<Cadastro> pessoas) {
		this.pessoas = validadorLista(pessoas);
	}

	public List<Cadastro> getPessoas() {
		return Collections.unmodifiableList(pessoas); //evita modificaçõe na lista
	}

	public double menorAltura() {
		return pessoas.stream().mapToDouble(x -> x.getAltura()).min().orElse(0.0);
	}

	public double maiorAltura() {
		return pessoas.stream().mapToDouble(x -> x.getAltura()).max().orElse(0.0);
	}

	public double mediaDasAlturasFeminino() {
		return pessoas.stream().filter(x -> x.getGenero() == 'F').mapToDouble(x -> x.getAltura()).average().orElse(0.0);
	}

	public long quantidadeDeHomens() {
		return pessoas.stream().filter(x -> x.getGenero() == 'M').count();
	}

	private static List<Cadastro> validadorLista(List<Cadastro> pessoas) {
		if (pessoas == null || pessoas.isEmpty()) {
			throw new IllegalArgumentException("A lista de cadastro de pessoas não pode estar vazia ou nula.");
		}
		// valida a referência do objeto cadastro
		for (Cadastro pessoa : pessoas) {
			if (pessoa == null)
				throw new IllegalArgumentException("A lista não pode conter cadastro nulo.");
		}

		validadorDeId(pessoas);
		return pessoas;
	}

	private static void validadorDeId(List<Cadastro> pessoas) {
		for (int i = 0; i < pessoas.size(); i++) {
			Cadastro idAtual = pessoas.get(i);
			for (int j = i + 1; j < pessoas.size(); j++) {
				Cadastro idProximo = pessoas.get(j);
				if (idAtual.getId().equals(idProximo.getId())) {
					throw new IllegalArgumentException("Id duplicado: " + idAtual.getId());
				}
			}
		}

	}

}
