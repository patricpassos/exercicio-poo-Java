package entities;

public class GrupoAlunos {

	private final Aluno[] alunos;

	public GrupoAlunos(Aluno[] alunos) {
		this.alunos = validadorVetorAluno(alunos);
	}

	public String[] nomeDosAprovados() {
		String[] vetAprovados = new String[qtdAlunosAprovados()];
		int indice = 0;
		for (Aluno aluno : alunos) {
			if (aluno.mediaNotas() > 6.0) {
				vetAprovados[indice++] = aluno.getNome();
			}
		}
		return vetAprovados;
	}

	private int qtdAlunosAprovados() {
		int cont = 0;
		for (Aluno aprovados : alunos) {
			if (aprovados.mediaNotas() > 6.0) {
				cont++;
			}
		}
		return cont;
	}

	private static Aluno[] validadorVetorAluno(Aluno[] alunos) {
		if (alunos == null || alunos.length == 0) {
			throw new IllegalArgumentException("O vetor de alunos não pode ser nulo ou vazio.");
		}
		for (Aluno a : alunos) {
			if (a == null) {
				throw new IllegalArgumentException("Nenhuma posição do vetor de alunos pode ser nula.");
			}
		}
		return alunos;
	}

}
