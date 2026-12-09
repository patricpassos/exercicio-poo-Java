package application;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import entities.Negativos;

public class ProgramNegativos {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Quantos numeros você vai digitar? ");
			int num = sc.nextInt();
			if (num <= 0) {
				throw new IllegalArgumentException("A quantidade deve ser pelo menos 1.");
			}

			List<Integer> listaNumeros = new ArrayList<>();

			for (int i = 0; i < num; i++) {
				System.out.print("Digite um numero: ");
				Integer n = sc.nextInt();
				listaNumeros.add(n);
			}

			Negativos resultado = new Negativos(listaNumeros);

			System.out.println(resultado);

		} catch (IllegalArgumentException e) {
			System.err.println(e.getMessage());
		} catch (InputMismatchException r) {
			System.err.println("Error: entrada inválida!");
		} finally {
			sc.close();
		}

	}

}
