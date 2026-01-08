package com.javanauta.operadora_cartao_credito.application.services;

import java.time.LocalDate;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.javanauta.operadora_cartao_credito.application.domain.CartaoDomain;
import com.javanauta.operadora_cartao_credito.application.domain.ClienteDomain;

@Service
public class GeraDadosCartaoService {

	private static final String PREFIXO_NUMERO_CARTAO = "4000";
	private static int TAMANHO_NUMERO_CARTAO = 16;

	public CartaoDomain gerarParaCliente(ClienteDomain cliente) {
		String numeroCartao = gerarNumeroCartao();
		LocalDate dataExpiracao = gerarDataExpiracao();
		String cvv = gerarCVV();
		double limiteCredito = determinarLimiteCredito(cliente);

		return new CartaoDomain(numeroCartao, dataExpiracao, cvv, limiteCredito, cliente, cliente.getCartao().getUltimaAlteracaoLimite(),
                cliente.getCartao().getDataVencimentoFatura());
	}

	private String gerarNumeroCartao() {
		Random random = new Random();
		StringBuilder numeroCartao = new StringBuilder(PREFIXO_NUMERO_CARTAO);

		for (int i=0; i < TAMANHO_NUMERO_CARTAO - PREFIXO_NUMERO_CARTAO.length(); i++) {
			numeroCartao.append(random.nextInt(10));
		}

		return numeroCartao.toString();
	}


	private LocalDate gerarDataExpiracao() {
	    Random random = new Random();

	    LocalDate hoje = LocalDate.now();
	    int diasAleatorios = random.nextInt(5 * 365); // até 5 anos

	    return hoje.plusDays(diasAleatorios);
	}

	private String gerarCVV() {
		Random random = new Random();
		return String.format("%03d", random.nextInt(1000));
	}

	private double determinarLimiteCredito(ClienteDomain cliente) {
		int idade = cliente.getIdade();
		double salario = cliente.getRendaMensal();

		if(idade >=18 && idade <=25) {
			if(salario < 3000) {
				return 1000.00;
			} else if(salario < 6000) {
				return 3000.00;
			} else {
				return 5000.00;
			}
		} else if(idade >= 26 && idade <= 40) {
			if(salario < 4000) {
				return 2000.00;
			} else if (salario < 8000) {
				return 5000.00;
			} else {
				return 10000.00;
			}
		} else {
			if (salario < 5000) {
				return 3000.00;
			} else if (salario < 10000) {
				return 8000.00;
			} else {
				return 15000.00;
			}
		}
	}

}
