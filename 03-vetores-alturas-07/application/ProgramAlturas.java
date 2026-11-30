package application;

import java.util.Locale;
import java.util.Scanner;

import entities.GrupoPessoas;
import entities.Pessoa;

public class ProgramAlturas {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.print("Quantas Pessoa serão digitadas? ");
			int numPessoas = sc.nextInt();
			if(numPessoas <= 0) {
				throw new IllegalArgumentException("O número de pessoas deve ser pelo menos 1.");
			}
			
			Pessoa[] vet = new Pessoa[numPessoas];
			
			for(int i = 0; i < vet.length; i++) {
				sc.nextLine();
				System.out.printf("Dados da %d° pessoa%n", i + 1);
				
				System.out.print("Nome: ");
				String nome = sc.nextLine();
				System.out.print("Idade: ");
				int idade = sc.nextInt();
				System.out.print("Altura: ");
				double altura = sc.nextDouble();
				vet[i] = new Pessoa(nome, idade, altura);
			}
			
			GrupoPessoas pessoas = new GrupoPessoas(vet);
			System.out.printf("\nAltura média: %.2f%n", pessoas.alturaMedia());
			System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n", pessoas.porcentagemMenoresDe16());
			
			String[] menores = pessoas.nomeMenoresDe16();
			for (int i = 0; i < menores.length; i++) {
				System.out.println(menores[i]);
			}
			
		} catch (IllegalArgumentException e) {
			System.err.println(e.getMessage());
		} finally {
			sc.close();
		}

	}

}
