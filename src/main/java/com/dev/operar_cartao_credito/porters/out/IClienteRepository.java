package com.dev.operar_cartao_credito.porters.out;

import com.dev.operar_cartao_credito.application.domain.ClienteDomain;

import java.util.Optional;

public interface IClienteRepository {

    ClienteDomain salvar(ClienteDomain clientDomain);

    Boolean buscarUsuarioPorEmail(String email);

    Optional<ClienteDomain> buscarUsuarioPorCpf(String cpf);
}
