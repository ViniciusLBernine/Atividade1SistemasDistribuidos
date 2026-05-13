package br.edu.utfpr.td.tsi.logistica.model;

public class Endereco {
	private String cep;
	private String logradouro;
	private String bairro;
	private String cidade;
	private String uf;

	public Endereco cep(String cep) {
		this.cep = cep;
		return this;
	}

	public Endereco logradouro(String logradouro) {
		this.logradouro = logradouro;
		return this;
	}

	public Endereco bairro(String bairro) {
		this.bairro = bairro;
		return this;
	}

	public Endereco cidade(String cidade) {
		this.cidade = cidade;
		return this;
	}

	public Endereco uf(String uf) {
		this.uf = uf;
		return this;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

	public String getBairro() {
		return bairro;
	}

	public void setBairro(String bairro) {
		this.bairro = bairro;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}
}
