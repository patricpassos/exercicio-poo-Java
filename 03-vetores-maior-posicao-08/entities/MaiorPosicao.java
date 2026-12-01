package entities;

public class MaiorPosicao {

	private final double[] vetor;

	public MaiorPosicao(double[] vetor) {
		this.vetor = validadorPosicao(vetor);
	}
	
	public double maiorValor() {
		double maior = vetor[0];
		for(int i = 1; i < vetor.length; i++) {
			if(vetor[i] > maior) {
				maior = vetor[i];
			}
		}
		return maior;
	}
	
	public int posicaoMaiorValor() {
		double maior = vetor[0];
		int posicao = 0;
		for(int i = 1; i < vetor.length; i++) {
			if(vetor[i] > maior) {
				maior = vetor[i];
				posicao = i;
			}
		}
		return posicao;
	}
	
	private static double[] validadorPosicao(double[] vetor) {
		if(vetor == null || vetor.length == 0) {
			throw new IllegalArgumentException("O array de números não pode estar vazio.");
		}
		return vetor;
	}
}
