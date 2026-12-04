package entities;

public class GrupoAlunos {

	private final Aluno[] alunos;

	public GrupoAlunos(Aluno[] alunos) {
		this.alunos = validadorAluno(alunos);
	}
	
	//Calcular a media
	
	//vetor filtro com o nome dos aprovados
		//contador para iniciar o vetor de aprovados
	
	private static Aluno[] validadorAluno(Aluno[] alunos) {
		if(alunos == null || alunos.length == 0) {
			throw new IllegalArgumentException("O vetor de alunos não pode ser nulo ou vazio.");
		}
		for(Aluno a : alunos) {
			if (a == null) {
				throw new IllegalArgumentException("Nenhuma posição do vetor de alunos pode ser nula.");
			}
		}
		return alunos;
	}
	
}
