package application;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.AnaliseProduto;
import entities.CadastroProduto;

public class ProgramComerciante {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		try {
			System.out.print("Quantos produtos serao cadastrado: ");
			int quantidadeCadastro = sc.nextInt();
			if (quantidadeCadastro <= 0) throw new IllegalArgumentException("A lista dever ter pelo menos um item de cadastro.");

			List<CadastroProduto> listaProdutos = new ArrayList<>();

			for (int i = 0; i < quantidadeCadastro; i++) {
				sc.nextLine();
				System.out.printf("CADASTRO #%d%n", i + 1);
				System.out.print("Categoria: ");
				String categoria = sc.nextLine();

				System.out.print("Nome produto: ");
				String nome = sc.nextLine();

				System.out.print("Preço de compra ($): ");
				double precoDeCompra = sc.nextDouble();

				System.out.print("Preço de venda ($): ");
				double precoDeVenda = sc.nextDouble();

				listaProdutos.add(new CadastroProduto(categoria, nome, precoDeCompra, precoDeVenda));

				System.out.println();
			}

			AnaliseProduto resultado = new AnaliseProduto(listaProdutos);

			System.out.println("RELATÓRIO");
			System.out.println("Lucro abaixo de 10%: " + resultado.porcentagemAbaixoDe10());
			System.out.println("Lucro entre 10% e 20%: " + resultado.porcentagemLucroEntre10E20());
			System.out.println("Lucro acima de 20%: " + resultado.porcentagemMaiorDe20());
			
			System.out.printf("Valor total de compra: %.2f%n", resultado.valorTotalDasCompras());
			System.out.printf("Valor total de venda: %.2f%n", resultado.valorTotalDasVendas());
			System.out.printf("Lucro total: %.2f%n", resultado.lucroTotal());

		} catch (IllegalArgumentException e) {
			System.err.println(e.getMessage());
		} catch (InputMismatchException e) {
			System.err.println("Error: Entrada invalida.");
		} finally {
			sc.close();
		}
		
	}

}
