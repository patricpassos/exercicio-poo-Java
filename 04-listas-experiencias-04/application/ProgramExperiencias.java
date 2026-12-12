package application;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.AnaliseCobaias;
import entities.Cobaia;

public class ProgramExperiencias {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.print("Quantos casos de teste serão digitados: ");
			int casos = sc.nextInt();
			
			List<Cobaia> listaCobaias = new ArrayList<>();
			for(int i = 0; i < casos; i++) {
				System.out.printf("Cadastro cobaia #%d%n", i + 1);
				System.out.print("Quantidade de cobaias: ");
				Integer quantidade = sc.nextInt(); if(quantidade <= 0) throw new IllegalArgumentException("Deve ter pelo menos uma cobaia cadastrada");

				System.out.println("OPÇÕES: (R) Rato - (S) Sapo - (C) Coelho");
				System.out.print("Tipo de cobaia: ");
				Character animal = sc.next().toUpperCase().charAt(0);
				
				listaCobaias.add(new Cobaia(quantidade, animal));
				System.out.println();
			}
			
			AnaliseCobaias resultado = new AnaliseCobaias(listaCobaias);
			
			System.out.println("RELATÓRIO FINAL");
			System.out.printf("Total: %d Cobaias%n", resultado.totalDeCobaias());
			System.out.printf("Total de coelhos: %d%n", resultado.totalDeCoelhos());
			System.out.printf("Total de ratos: %d%n", resultado.totalDeRatos());
			System.out.printf("Total de sapos: %d%n", resultado.totalDeSapos());
			
			System.out.printf("Percentual de coelhos: %.2f%n", resultado.percentualDeCoelhos());
			System.out.printf("Percentual de ratos: %.2f%n", resultado.percentualDeRatos());
			System.out.printf("Percentual de sapos: %.2f%n", resultado.percentualDeSapos());
			
		} catch (IllegalArgumentException e) {
			System.err.println(e.getMessage());
		} catch (InputMismatchException e) {
			System.err.println("Error: Entrada invalida!");
		} finally {
			sc.close();
		}
		
		

	}

}
