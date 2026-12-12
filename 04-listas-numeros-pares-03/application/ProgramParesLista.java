package application;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import entities.Pares;

public class ProgramParesLista {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Quantos números você vai digitar? ");
			int n = sc.nextInt();
			if (n <= 0)
				throw new IllegalArgumentException("A quantidade deve ser pelo menos 1.");

			List<Integer> numeros = new ArrayList<>();

			for (int i = 0; i < n; i++) {
				System.out.print("Digite um numero: ");
				Integer num = sc.nextInt();
				numeros.add(num);
			}

			Pares numPares = new Pares(numeros);

			System.out.println("NUMEROS PARES:");
			if (numPares.listaDeNumerosPares().isEmpty()) {
				System.out.print("Não existe numeros PARES na coleção");
			} else {
				for (Integer pares : numPares.listaDeNumerosPares()) {
					System.out.print(pares + " ");
				}
			}

			System.out.printf("%n%nQUANTIDADE DE PARES = %d", numPares.quantidadeDeNumerosPares());
			
		} catch (IllegalArgumentException e) {
			System.err.println(e.getMessage());
		} catch (InputMismatchException e) {
			System.err.println("Error: entrada inválida");
		} finally {
			sc.close();
		}

	}

}
