package com.javanauta.operadora_cartao_credito.porters.out;

import java.util.Optional;

import com.javanauta.operadora_cartao_credito.application.domain.ClienteDomain;

public interface IClienteRepository {


	ClienteDomain save(ClienteDomain cliente);

	Boolean buscarUsuarioPorEmail(String email);

	Optional<ClienteDomain> findByCpf(String cpf);

}
