package application;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

import entities.AbaixoDaMedia;

public class ProgramAbaixoDaMedia {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Quantos elementos vai ter o vetor? ");
			int n = sc.nextInt();
			if (n <= 0) {
				throw new IllegalArgumentException("O tamanho do array deve ser maior que zero.");
			}

			double[] vet = new double[n];

			for (int i = 0; i < vet.length; i++) {
				System.out.print("Digite um numero: ");
				vet[i] = sc.nextDouble();
			}

			AbaixoDaMedia valor = new AbaixoDaMedia(vet);

			System.out.printf("%nMEDIA DO VETOR = %.3f%n", valor.calculoMedia());
			System.out.println("ELEMENTOS ABAIXO DA MEDIA:");
			double[] valores = valor.valoresAbaixoDaMedia();
			for (double v : valores) {
				System.out.println(v);
			}
		} catch (IllegalArgumentException e) {
			System.err.println(e.getMessage());
		} catch (InputMismatchException i) {
			System.err.println("Entrada inválida: digite apenas números no formato esperado.");
		} finally {
			sc.close();
		}

	}

}
