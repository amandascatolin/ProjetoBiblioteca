package br.edu.ifcvideira.beans;

public class Autor {
	private int cdautor;
	private String nmautor;
	private String dataautor;
	private String nationautor;
	private String biografia;
	public int getCdautor() {
		return cdautor;
	}
	public void setCdautor(int cdautor) {
		this.cdautor = cdautor;
	}
	public String getNmautor() {
		return nmautor;
	}
	public void setNmautor(String nmautor) {
		this.nmautor = nmautor;
	}

	public String getDataautor() {
		return dataautor;
	}
	public void setDataautor(String dataautor) {
		this.dataautor = dataautor;
	}
	public String getNationautor() {
		return nationautor;
	}
	public void setNationautor(String nationautor) {
		this.nationautor = nationautor;
	}
	public String getBiografia() {
		return biografia;
	}
	public void setBiografia(String biografia) {
		this.biografia = biografia;
	}
}
