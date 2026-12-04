package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Aluno;
import entities.GrupoAlunos;

public class ProgramAlunos {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantos alunos serão digitados: ");
		int cadastro = sc.nextInt();
		
		Aluno[] vetAluno = new Aluno[cadastro];
		
		for(int i = 0; i < vetAluno.length; i++) {
			sc.nextLine();
			System.out.print("Nome: ");
			String nome = sc.nextLine();
			System.out.print("Id: ");
			String id = sc.nextLine();
			System.out.print("Nota 1° bimestre: ");
			double nota01 = sc.nextDouble();
			System.out.print("Nota 2° bimestre: ");
			double nota02 = sc.nextDouble();
			System.out.print("Nota 3° bimestre: ");
			double nota03 = sc.nextDouble();
			System.out.print("Nota 4° bimestre: ");
			double nota04 = sc.nextDouble();
			
			GrupoAlunos alunos = new GrupoAlunos(vetAluno);
			
		}
		
		sc.close();

	}

}
