package application;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entitdades.ListaSoma;

public class ProgramSoma {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Quantos numeros você vai digitar: ");
			int num = sc.nextInt();
			if (num <= 0)
				throw new IllegalArgumentException("Valor para lista deve ser pelo menos 1.");

			List<Double> lista = new ArrayList<>();
			for (int i = 0; i < num; i++) {
				System.out.print("Digite um numero: ");
				double numero = sc.nextDouble();
				lista.add(numero);
			}
			
			ListaSoma resultado = new ListaSoma(lista);
			
			System.out.print("\nVALORES = ");
			resultado.getListaNumeros().forEach(x -> System.out.print(x + "  "));
			
			System.out.printf("%nSOMA = %.2f%n", resultado.calculoSoma());
			System.out.printf("MEDIA = %.2f%n", resultado.calculoMedia());
			
			
		} catch (IllegalArgumentException e) {
			System.err.println(e.getMessage());
		} catch (InputMismatchException e) {
			System.err.println("Error: Entrada invalida!");
		} finally {
			sc.close();
		}

	}

}
