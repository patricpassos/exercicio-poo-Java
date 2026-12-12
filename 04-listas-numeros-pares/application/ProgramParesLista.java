package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Pares;

public class ProgramParesLista {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quants números você vai digitar? ");
		int n =sc.nextInt();
		
		List<Integer> numeros = new ArrayList<>();
		
		for(int i = 0; i < n; i++) {
			System.out.print("Digite um numero: ");
			Integer num = sc.nextInt();
			numeros.add(num);
		}
		
		Pares numPares = new Pares(numeros);
		
		System.out.println(numPares.numerosPares());
		
		
		sc.close();

	}

}
