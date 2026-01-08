package com.javanauta.operadora_cartao_credito.adapters.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.javanauta.operadora_cartao_credito.adapters.in.dto.request.ClienteRequestDTO;
import com.javanauta.operadora_cartao_credito.adapters.out.entities.ClienteEntity;
import com.javanauta.operadora_cartao_credito.application.domain.CartaoDomain;
import com.javanauta.operadora_cartao_credito.application.domain.ClienteDomain;

@Mapper(componentModel = "spring" )
public interface IClienteMapper {

	ClienteEntity paraEntity(ClienteDomain clienteDomain);

	ClienteDomain paraDomain(ClienteEntity clienteEntity);

	@Mapping(target="cartao", expression = "java(toCartaoDomain(cliente))")
	ClienteDomain toDomain(ClienteRequestDTO clienteRequestDTO);

	ClienteRequestDTO toResponse(ClienteDomain clienteDomain);

	@Mapping(source="dataVencimentoFatura", target="dataVencimentoFatura")
	CartaoDomain toCartaoDomain(ClienteRequestDTO clienteRequestDTO);
}
