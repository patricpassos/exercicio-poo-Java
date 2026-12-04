package entities;

public class Aluno {

	private final String nome;
	private final String id;
	private double nota01;
	private double nota02;
	private double nota03;
	private double nota04;
	
	/*public Aluno(String nome, String id) {
		this.nome = validadorStr(nome);
		this.id = validadorStr(id);
	}*/
	
	public Aluno(String nome, String id, double nota01, double nota02, double nota03, double nota04) {
		this.nome = validadorStr(nome);
		this.id = validadorStr(id);
		this.nota01 = validadorNota(nota01);
		this.nota02 = validadorNota(nota02);
		this.nota03 = validadorNota(nota03);
		this.nota04 = validadorNota(nota04);
	}
	
	public double getNota01() {
		return nota01;
	}

	public void setNota01(double nota01) {
		this.nota01 = nota01;
	}

	public double getNota02() {
		return nota02;
	}

	public void setNota02(double nota02) {
		this.nota02 = nota02;
	}

	public double getNota03() {
		return nota03;
	}

	public void setNota03(double nota03) {
		this.nota03 = nota03;
	}

	public double getNota04() {
		return nota04;
	}

	public void setNota04(double nota04) {
		this.nota04 = nota04;
	}

	public String getNome() {
		return nome;
	}

	public String getId() {
		return id;
	}

	private static String validadorStr(String str) {
		if(str == null || str.isBlank()) {
			throw new IllegalArgumentException("Entrada inválida.");
		}
		return str.trim();
	}
	
	private static double validadorNota(double nota) {
		if(nota < 0.0 || nota > 10.0) {
			throw new IllegalArgumentException("Nota inválida.");
		}
		return nota;
	}
	
}
