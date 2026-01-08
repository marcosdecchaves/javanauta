package com.javanauta.operadora_cartao_credito.application.services;

import org.springframework.stereotype.Service;

import com.javanauta.operadora_cartao_credito.adapters.in.IClienteService;
import com.javanauta.operadora_cartao_credito.application.domain.CartaoDomain;
import com.javanauta.operadora_cartao_credito.application.domain.ClienteDomain;
import com.javanauta.operadora_cartao_credito.porters.out.IClienteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements IClienteService {

	private final IClienteRepository clienteRepository;
	private GeraDadosCartaoService geraCartao;

	@Override
	public ClienteDomain solicitarCartao(ClienteDomain cliente) {
		if(clienteRepository.buscarUsuarioPorEmail(cliente.getEmail())) {
			throw new IllegalArgumentException("Cliente Já possui um email associado");
		}

		CartaoDomain cartao = geraCartao.gerarParaCliente(cliente);
		cliente.setCartao(cartao);

		return clienteRepository.save(cliente);
	}

	@Override
	public ClienteDomain buscarPorCpf(String cpf) {
		return clienteRepository.findByCpf(cpf).orElseThrow(()-> new IllegalArgumentException("Cliente nao encontrado"));
	}

}
