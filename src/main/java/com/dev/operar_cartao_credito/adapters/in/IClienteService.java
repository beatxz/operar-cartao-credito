package com.dev.operar_cartao_credito.adapters.in;

import com.dev.operar_cartao_credito.application.domain.ClienteDomain;

public interface IClienteService {

    ClienteDomain solicitarCartao(ClienteDomain cliente);

    ClienteDomain buscarPorCpf(String cpf);

}
