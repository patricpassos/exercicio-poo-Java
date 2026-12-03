package entities;

public class AbaixoDaMedia {

	private final double[] vetor;

	public AbaixoDaMedia(double[] vetor) {
		this.vetor = validadorVetor(vetor);
	}

	public double calculoMedia() {
		double soma = 0.0;
		for (double s : vetor) {
			soma += s;
		}
		return soma / vetor.length;
	}

	public double[] valoresAbaixoDaMedia() {
		double media = calculoMedia();
		double[] numeros = new double[contAbaixoDaMedia()];
		int indice = 0;
		for (int i = 0; i < vetor.length; i++) {
			if (vetor[i] < media) {
				numeros[indice] = vetor[i];
				indice++;
			}
		}
		return numeros;
	}

	private int contAbaixoDaMedia() {
		double media = calculoMedia();
		int cont = 0;
		for (double n : vetor) {
			if (n < media) {
				cont++;
			}
		}
		return cont;
	}

	private static double[] validadorVetor(double[] vetor) {
		if (vetor == null || vetor.length == 0) {
			throw new IllegalArgumentException("O array de números não pode estar vazio.");
		}
		return vetor;
	}

}
