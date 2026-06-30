package br.edu.ifcvideira.beans;

public class Livro {
	private int cdlivro;
	private String titulolivro;
	private int cdautor;
	private int cdgenero;
	private int anolivro;
	
	public Livro() {
		
	}
	public int getCdlivro() {
		return cdlivro;
	}
	
	public void setCdlivro(int cdlivro) {
		this.cdlivro = cdlivro;
	}
	public String getTitulolivro() {
		return titulolivro;
	}
	public void setTitulolivro(String titulolivro) {
		this.titulolivro = titulolivro;
	}
	public int getCdautor() {
		return cdautor;
	}
	public void setCdautor(int cdautor) {
		this.cdautor = cdautor;
	}
	public int getCdgenero() {
		return cdgenero;
	}
	public void setCdgenero(int cdgenero) {
		this.cdgenero = cdgenero;
	}
	public int getAnolivro() {
		return anolivro;
	}
	public void setAnolivro(int anolivro) {
		this.anolivro = anolivro;
	}
}
