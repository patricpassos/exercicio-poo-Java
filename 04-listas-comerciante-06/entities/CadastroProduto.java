package entities;

import entities.enums.Categoria;

public class CadastroProduto {

	private Categoria categoria;
	private String nome;
	private Double precoCompra;
	private Double precoVenda;

	public CadastroProduto(String categoria, String nome, Double precoCompra, Double precoVenda) {
		this.categoria = Categoria.validacaoCategoria(categoria);
		this.nome = validadorNome(nome);
		this.precoCompra = validadorPreco(precoCompra);
		this.precoVenda = validadorPreco(precoVenda);
	}
	
	public String getCategoria() {
		return categoria.name().toLowerCase();
	}

	public String getNome() {
		return nome;
	}

	public Double getPrecoCompra() {
		return precoCompra;
	}

	public void setPrecoCompra(Double precoCompra) {
		this.precoCompra = precoCompra;
	}

	public Double getPrecoVenda() {
		return precoVenda;
	}

	public void setPrecoVenda(Double precoVenda) {
		this.precoVenda = precoVenda;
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
