package application;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

import entities.Aluno;
import entities.GrupoAlunos;

public class ProgramAlunos {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Quantos alunos serão digitados: ");
			int cadastro = sc.nextInt();
			if(cadastro <= 0) throw new IllegalArgumentException("O número de alunos deve ser pelo menos 1.");

			Aluno[] vetAluno = new Aluno[cadastro];

			for (int i = 0; i < vetAluno.length; i++) {
				sc.nextLine();
				System.out.printf("CADASTRO DO %d° ALUNO%n", i + 1);
				System.out.print("Nome: ");
				String nome = sc.nextLine();
				System.out.print("Id: ");
				String id = sc.next();
				System.out.print("Nota 1° bimestre: ");
				double nota01 = sc.nextDouble();
				System.out.print("Nota 2° bimestre: ");
				double nota02 = sc.nextDouble();
				System.out.print("Nota 3° bimestre: ");
				double nota03 = sc.nextDouble();
				System.out.print("Nota 4° bimestre: ");
				double nota04 = sc.nextDouble();
				System.out.println();

				vetAluno[i] = new Aluno(nome, id, nota01, nota02, nota03, nota04);
			}

			GrupoAlunos alunos = new GrupoAlunos(vetAluno);
			String[] aprovados = alunos.nomeDosAprovados();
			System.out.println("Alunos aprovados:");
			for (String nome : aprovados) {
				System.out.println(nome);
			}
			
		} catch (IllegalArgumentException e) {
			System.err.println(e.getMessage());
		} catch (InputMismatchException e) {
			System.err.println("Entrada inválida");
		} finally {
			sc.close();
		}

	}

}
