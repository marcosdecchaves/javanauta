package com.javanauta.operadora_cartao_credito.application.domain;

public class EnderecoDomain {

	private Long id;
	private String rua;
	private Long numero;
	private String complemento;
	private String cidade;
	private String estado;
	private String cep;
	private ClienteDomain clienteDomain;

	public EnderecoDomain() {

	}

	public EnderecoDomain(Long id, String rua, Long numero, String complemento, String cidade, String estado,
			String cep, ClienteDomain clienteDomain) {
		super();
		this.id = id;
		this.rua = rua;
		this.numero = numero;
		this.complemento = complemento;
		this.cidade = cidade;
		this.estado = estado;
		this.cep = cep;
		this.clienteDomain = clienteDomain;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRua() {
		return rua;
	}

	public void setRua(String rua) {
		this.rua = rua;
	}

	public Long getNumero() {
		return numero;
	}

	public void setNumero(Long numero) {
		this.numero = numero;
	}

	public String getComplemento() {
		return complemento;
	}

	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public ClienteDomain getClienteDomain() {
		return clienteDomain;
	}

	public void setClienteDomain(ClienteDomain clienteDomain) {
		this.clienteDomain = clienteDomain;
	}



}
