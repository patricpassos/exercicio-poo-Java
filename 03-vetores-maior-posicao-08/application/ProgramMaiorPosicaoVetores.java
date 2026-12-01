package application;

import java.util.Locale;
import java.util.Scanner;

import entities.MaiorPosicao;

public class ProgramMaiorPosicaoVetores {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantos números você vai digitar? ");
		int num = sc.nextInt();
		
		double[] vet = new double[num];
		
		for(int i = 0; i < vet.length; i++) {
			System.out.print("Digite um numero: ");
			double n = sc.nextDouble();
			vet[i] = n;
		}
		
		MaiorPosicao resultado = new MaiorPosicao(vet);
		
		System.out.printf("%nMAIOR VALOR = %.1f%n", resultado.maiorValor());
		System.out.printf("POSICÃO DO MAIOR VALOR = %d", resultado.posicaoMaiorValor());
		
		sc.close();

	}

}
