package entities;

import java.util.List;

public class AnaliseProduto {

	private final List<CadastroProduto> produtos;
	
	public AnaliseProduto(List<CadastroProduto> produtos) {
		this.produtos = validadorLista(produtos);
	}
	
	public long porcentagemAbaixoDe10() {
		return produtos.stream().filter(p -> p.porcentagemLucro() < 10).count();
	}
	
	public long porcentagemLucroEntre10E20() {
		return produtos.stream().filter(p -> p.porcentagemLucro() >= 10 && p.porcentagemLucro() <= 20).count();
	}
	
	public long porcentagemMaiorDe20() {
		return produtos.stream().filter(p -> p.porcentagemLucro() > 20).count();
	}
	
	public double valorTotalDasCompras() {
		return produtos.stream().mapToDouble(CadastroProduto::getPrecoCompra).sum();
	}

	public double valorTotalDasVendas() {
		return produtos.stream().mapToDouble(CadastroProduto::getPrecoVenda).sum();
	}
	
	public double lucroTotal() {
		return valorTotalDasVendas() - valorTotalDasCompras();
	}
	
	private static List<CadastroProduto> validadorLista(List<CadastroProduto> listaProdutos){
		if(listaProdutos == null || listaProdutos.isEmpty()) throw new IllegalArgumentException("A  lista de produtos cadastrados não pode ser nulo ou vazia.");
		
		if(listaProdutos.stream().anyMatch(x -> x == null)) throw new IllegalArgumentException("A lista não pode ter produtos nulos.");
		
		return List.copyOf(listaProdutos);
		
	}
	
}
