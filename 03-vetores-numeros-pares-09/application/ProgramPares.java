package application;

import java.util.InputMismatchException;
import java.util.Scanner;

import entities.NumerosPares;

public class ProgramPares {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Quantos numeros você vai digitar? ");
			int num = sc.nextInt();
			if (num <= 0) {
				throw new IllegalArgumentException("O tamanho do array deve ser maior que zero.");
			}
			int[] vet = new int[num];

			for (int i = 0; i < vet.length; i++) {
				System.out.print("Digite um numero: ");
				int numero = sc.nextInt();
				vet[i] = numero;
			}

			NumerosPares pares = new NumerosPares(vet);

			int[] valoresPares = pares.numerosPares();
			System.out.println("NUMEROS PARES:");
			for (int valor : valoresPares) {
				System.out.print(valor + " ");
			}

			System.out.printf("%nQUANTIDADE DE NUMEROS PARES = %d%n", pares.quantidadeNumerosPares());
			
		} catch (IllegalArgumentException e) {
			System.err.println(e.getMessage());
		} catch (InputMismatchException e) {
			System.err.println("Entrada inválida: digite apenas números no formato esperado.");
		} finally {
			sc.close();
		}

	}

}
