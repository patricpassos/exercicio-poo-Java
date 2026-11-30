package application;

import java.util.Locale;
import java.util.Scanner;

public class ProgramAlturas {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantas Pessoas serão digitadas? ");
		int numPessoas = sc.nextInt();
		
		
		
		sc.close();

	}

}
