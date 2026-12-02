package entities;

public class NumerosPares {

	private final int[] vetor;

	public NumerosPares(int[] vetor) {
		this.vetor = validadorNumeros(vetor);
	}

	public int[] numerosPares() {
		int[] numPares = new int[quantidadeNumerosPares()];
		int indice = 0;
		for (int i = 0; i < vetor.length; i++) {
			if (vetor[i] % 2 == 0) {
				numPares[indice] = vetor[i];
				indice++;
			}
		}
		return numPares;
	}

	public int quantidadeNumerosPares() {
		int cont = 0;
		for (int p : vetor) {
			if (p % 2 == 0) {
				cont++;
			}
		}
		return cont;
	}

	private static int[] validadorNumeros(int[] vetor) {
		if (vetor == null || vetor.length == 0) {
			throw new IllegalArgumentException("O array de números não pode estar vazio.");
		}
		return vetor;
	}
}
