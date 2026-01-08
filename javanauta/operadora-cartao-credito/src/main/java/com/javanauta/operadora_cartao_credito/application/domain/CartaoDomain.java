package com.javanauta.operadora_cartao_credito.application.domain;

import java.time.LocalDate;

public class CartaoDomain {

	private Long id;
	private String numero;
	private LocalDate dataExpiracao;
	private String cvv;
	private double limite;
	private double avaiableLimit;
	private LocalDate ultimaAlteracaoLimite;
	private Integer dataVencimentoFatura;
	private ClienteDomain cliente;

	public CartaoDomain() {

	}

	public CartaoDomain(String numeroCartao, LocalDate dataExpiracao, String cvv, double limiteCredito, ClienteDomain cliente, LocalDate ultimaAlteracaoLimite, Integer dataVencimentoFatura) {

	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public LocalDate getDataExpiracao() {
		return dataExpiracao;
	}

	public void setDataExpiracao(LocalDate dataExpiracao) {
		this.dataExpiracao = dataExpiracao;
	}

	public String getCvv() {
		return cvv;
	}

	public void setCvv(String cvv) {
		this.cvv = cvv;
	}

	public double getLimite() {
		return limite;
	}

	public void setLimite(double limite) {
		this.limite = limite;
	}

	public double getAvaiableLimit() {
		return avaiableLimit;
	}

	public void setAvaiableLimit(double avaiableLimit) {
		this.avaiableLimit = avaiableLimit;
	}

	public LocalDate getUltimaAlteracaoLimite() {
		return ultimaAlteracaoLimite;
	}

	public void setUltimaAlteracaoLimite(LocalDate ultimaAlteracaoLimite) {
		this.ultimaAlteracaoLimite = ultimaAlteracaoLimite;
	}

	public Integer getDataVencimentoFatura() {
		return dataVencimentoFatura;
	}

	public void setDataVencimentoFatura(Integer dataVencimentoFatura) {
		this.dataVencimentoFatura = dataVencimentoFatura;
	}

	public ClienteDomain getCliente() {
		return cliente;
	}

	public void setCliente(ClienteDomain cliente) {
		this.cliente = cliente;
	}



}
