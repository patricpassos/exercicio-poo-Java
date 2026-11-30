package entities;

public class GrupoPessoas {
	
	private final Pessoa[] pessoas;

	public GrupoPessoas(Pessoa[] pessoas) {
		this.pessoas = validadorDePessoas(pessoas);
	}
	
	public double alturaMedia() {
		double soma = 0.0;
		for(Pessoa altura : pessoas) {
			soma += altura.getAltura();
		}
		return soma / pessoas.length;
	}
	
	public double porcentagemMenoresDe16() {
		return (contarMenoresDe16() * 100.0) / pessoas.length;
	}
	
	//filtro de vetores
	public String[] nomeMenoresDe16() {
		String[] nomes = new String[contarMenoresDe16()];
		int index = 0;
		for (Pessoa p : pessoas) {
			if (p.getIdade() < 16) {
				nomes[index++] = p.getNome();
			}
		}
		return nomes;
	}
	
	private int contarMenoresDe16() {
		int cont = 0;
		for (Pessoa p : pessoas) {
			if (p.getIdade() < 16) {
				cont++;
			}
		}
		return cont;
	}

	private static Pessoa[] validadorDePessoas(Pessoa[] pessoas) {
		if(pessoas == null || pessoas.length == 0) {
			throw new IllegalArgumentException("O vetor de pessoas não pode ser nulo ou vazio.");
		}
		
		for(Pessoa p : pessoas) {
			if(p == null) {
				throw new IllegalArgumentException("Nenhuma posição do vetor de pessoas pode ser nula.");
			}
		}
		return pessoas;
	}
}
