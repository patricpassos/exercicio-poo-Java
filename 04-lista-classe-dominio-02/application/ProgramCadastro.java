package application;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Analise;
import entities.Cadastro;

public class ProgramCadastro {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Quantas pessoas serão cadastrada: ");
			int cadastro = sc.nextInt();
			
			List<Cadastro> listaCadastro = new ArrayList<>();
			
			for(int i = 0; i < cadastro; i++) {
				System.out.printf("CADASTRO #%d°%n", i + 1);
				System.out.print("Id: ");
				Integer id = sc.nextInt();
				
				System.out.print("Nome: ");
				sc.nextLine();
				String nome = sc.nextLine();
				
				System.out.print("Genero: ");
				Character genero = sc.next().toUpperCase().charAt(0);
				
				System.out.print("Peso: ");
				Double peso = sc.nextDouble();
				
				System.out.print("Altura: ");
				Double altura = sc.nextDouble();
				System.out.println();
				listaCadastro.add(new Cadastro(id, nome, genero, altura, peso));
				
			}
			
			Analise resultado = new Analise(listaCadastro);
			
			resultado.getPessoas().stream().forEach(System.out::println);
			
			resumoAnalise(resultado);
			
			System.out.print("\nDigite o ID da pessoa para atualizar o peso: ");
			int idBusca = sc.nextInt();
			
			Cadastro idEncontrado = null; //declaração de referência
			for(Cadastro c : resultado.getPessoas()) {
				if(idBusca == c.getId()) {
					idEncontrado = c;
					break;
				}
			}
			
			if(idEncontrado == null) {
				System.out.println("Cadastro não encontrado para o ID: " + idBusca + ".");
			} else {
				System.out.print("Novo peso (kg): ");
				double pesoAtual = sc.nextDouble();
				idEncontrado.setPeso(pesoAtual);
				System.out.println("Peso atualizado!");
				System.out.println(idEncontrado);
			}

			
		} catch (IllegalArgumentException e) {
			System.err.println(e.getMessage());
		} catch (InputMismatchException e) {
			System.err.println("ERROR: Entrada invalida!");
		} finally {
			sc.close();
		}

	}

	public static void resumoAnalise(Analise resultado) {
		System.out.println("\n--- RESUMO DA ANÁLISE ---");
		System.out.printf("Menor altura: %.2f%n", resultado.menorAltura());
		System.out.printf("Maior altura: %.2f%n", resultado.maiorAltura());
		System.out.printf("Média de altura (F): %.2f%n", resultado.mediaDasAlturasFeminino());
		System.out.printf("Quantidade de homens: %d%n", resultado.quantidadeDeHomens());
		
	}
}
