package com.javanauta.operadora_cartao_credito.adapters.in.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.javanauta.operadora_cartao_credito.adapters.in.IClienteService;
import com.javanauta.operadora_cartao_credito.adapters.in.dto.request.ClienteRequestDTO;
import com.javanauta.operadora_cartao_credito.adapters.in.dto.response.ClienteResponseDTO;
import com.javanauta.operadora_cartao_credito.adapters.mapper.IClienteMapper;
import com.javanauta.operadora_cartao_credito.application.domain.ClienteDomain;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/cliente")
public class ClienteController {

    private final IClienteService clienteService;
    private final IClienteMapper mapper;

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> solicitaCartao(@RequestBody ClienteRequestDTO clienteRequestDTO) {
        mapper.toResponse(clienteService.solicitarCartao(mapper.toDomain(clienteRequestDTO)));
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<ClienteRequestDTO> buscaClientePorCpf(@RequestParam String cpf) {
        ClienteDomain cliente = clienteService.buscarPorCpf(cpf);
        return ResponseEntity.ok(mapper.toResponse(cliente));
    }
}