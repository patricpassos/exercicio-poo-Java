package entities;

import entities.enums.Categoria;

public class CadastroProduto {

	private Categoria categoria;
	private String nome;
	private double precoCompra;
	private double precoVenda;

	public CadastroProduto(String categoria, String nome, Double precoCompra, Double precoVenda) {
		this.categoria = Categoria.validacaoCategoria(categoria);
		this.nome = validadorNome(nome);
		this.precoCompra = validadorPreco(precoCompra);
		this.precoVenda = validadorPreco(precoVenda);
	}
	
	public Categoria getCategoria() {
		return categoria;
	}

	public String getNome() {
		return nome;
	}

	public Double getPrecoCompra() {
		return precoCompra;
	}

	public Double getPrecoVenda() {
		return precoVenda;
	}

	public Double porcentagemLucro() {
		return (precoVenda - precoCompra) / precoCompra * 100.0;
	}

	private static String validadorNome(String nome) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("O NOME do produto não pode ser nulo.");
		}
		return nome.trim();
	}

	private static Double validadorPreco(Double preco) {
		if (preco == null || preco <= 0.0) {
			throw new IllegalArgumentException("O preço do produto deve ser nullo ou menor que zero.");
		}
		return preco;
	}

}
