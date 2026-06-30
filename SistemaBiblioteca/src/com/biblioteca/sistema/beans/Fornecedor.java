package br.edu.ifcvideira.beans;

public class Fornecedor {
	private int cdfornecedor;
	private String nmfornecedor;
	private String telefoneforn;
	private String emailforn;
	private int cdendereco;
	
	public Fornecedor() {
	
	}

	public int getCdfornecedor() {
		return cdfornecedor;
	}

	public void setCdfornecedor(int cdfornecedor) {
		this.cdfornecedor = cdfornecedor;
	}

	public String getNmfornecedor() {
		return nmfornecedor;
	}

	public void setNmfornecedor(String nmfornecedor) {
		this.nmfornecedor = nmfornecedor;
	}

	

	public String getTelefoneforn() {
		return telefoneforn;
	}

	public void setTelefoneforn(String telefoneforn) {
		this.telefoneforn = telefoneforn;
	}

	public String getEmailforn() {
		return emailforn;
	}

	public void setEmailforn(String emailforn) {
		this.emailforn = emailforn;
	}

	public int getCdendereco() {
		return cdendereco;
	}

	public void setCdendereco(int cdendereco) {
		this.cdendereco = cdendereco;
	}
	

}
