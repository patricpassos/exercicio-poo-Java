package entities;

public class Aluno {

	private final String nome;
	private final String id;
	private double nota01;
	private double nota02;
	private double nota03;
	private double nota04;

	public Aluno(String nome, String id, double nota01, double nota02, double nota03, double nota04) {
		this.nome = validadorStr(nome);
		this.id = validadorStr(id);
		this.nota01 = validadorNota(nota01);
		this.nota02 = validadorNota(nota02);
		this.nota03 = validadorNota(nota03);
		this.nota04 = validadorNota(nota04);
	}

	public String getId() {
		return id;
	}
	
	public String getNome() {
		return nome;
	}

	public double mediaDasNotas() {
		return (nota01 + nota02 + nota03 + nota04) / 4.0;
	}

	private static String validadorStr(String str) {
		if (str == null || str.isBlank()) {
			throw new IllegalArgumentException("Entrada inválida.");
		}
		return str.trim();
	}

	private static double validadorNota(double nota) {
		if (nota < 0.0 || nota > 10.0) {
			throw new IllegalArgumentException("Nota inválida.");
		}
		return nota;
	}

}
