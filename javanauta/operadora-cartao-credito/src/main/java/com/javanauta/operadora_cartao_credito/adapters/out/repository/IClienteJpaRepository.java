package com.javanauta.operadora_cartao_credito.adapters.out.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javanauta.operadora_cartao_credito.adapters.out.entities.ClienteEntity;

public interface IClienteJpaRepository extends JpaRepository<ClienteEntity, Long> {

	Boolean buscarUsuarioPorEmail(String email);

	Optional<ClienteEntity> findByCpf(String cpf);

}
