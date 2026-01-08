package com.javanauta.operadora_cartao_credito.adapters.out;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.javanauta.operadora_cartao_credito.adapters.mapper.IClienteMapper;
import com.javanauta.operadora_cartao_credito.adapters.out.repository.IClienteJpaRepository;
import com.javanauta.operadora_cartao_credito.application.domain.ClienteDomain;
import com.javanauta.operadora_cartao_credito.porters.out.IClienteRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ClienteRepositoryImpl implements IClienteRepository {

	private final IClienteJpaRepository clienteJpaRepository;
	private final IClienteMapper clienteMapper;


	@Override
	public ClienteDomain save(ClienteDomain cliente) {
		return clienteMapper.paraDomain(
				clienteJpaRepository.save(
						clienteMapper.paraEntity(cliente)
						)
				);
	}

	@Override
	public Boolean buscarUsuarioPorEmail(String email) {
		return clienteJpaRepository.buscarUsuarioPorEmail(email);
	}

	@Override
	public Optional<ClienteDomain> findByCpf(String cpf) {
		return clienteJpaRepository.findByCpf(cpf).map(clienteMapper::paraDomain);
	}

}
