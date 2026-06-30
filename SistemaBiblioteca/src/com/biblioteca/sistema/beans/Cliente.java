package br.edu.ifcvideira.beans;

public class Cliente {
	private int cdcliente;
	private String cpf;
	private int cdendereco;
	private String nmcliente;
	private String emailcliente;
	
	public Cliente() {
		
	}
	public int getCdcliente() {
		return cdcliente;
	}
	public void setCdCliente(int cdcliente) {
		this.cdcliente = cdcliente;
	}
	public String getCpf() {
		return cpf;
	}
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	public int getCdendereco() {
		return cdendereco;
	}
	public void setCdendereco(int cdendereco) {
		this.cdendereco = cdendereco;
	}
	public String getNmcliente() {
		return nmcliente;
	}
	public void setNmcliente(String nmcliente) {
		this.nmcliente = nmcliente;
	}
	public String getEmailcliente() {
		return emailcliente;
	}
	public void setEmailcliente(String emailcliente) {
		this.emailcliente = emailcliente;
	}
	
	
	

}
