package entities.enums;

import java.util.Arrays;

public enum Categoria {

	MERCEARIA,
	BEBIDAS,
	LIMPEZA,
	CONGELADOS;
	
	public static Categoria validacaoCategoria(String categoria) {
		if(categoria == null || categoria.isBlank()) {
			throw new IllegalArgumentException("A categoria do produto não pode ser nula");
		}

		return Arrays.stream(values())
		             .filter(categ -> categ.name().equalsIgnoreCase(categoria.trim()))
		             .findFirst()
		             .orElseThrow(() -> new IllegalArgumentException("A categoria " + categoria + " não existe."));
		
	}
}
