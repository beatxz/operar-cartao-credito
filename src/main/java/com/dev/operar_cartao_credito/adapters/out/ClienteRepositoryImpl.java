package com.dev.operar_cartao_credito.adapters.out;

import com.dev.operar_cartao_credito.adapters.mapper.ClienteMapper;
import com.dev.operar_cartao_credito.adapters.out.repositories.ClienteJpaRepository;
import com.dev.operar_cartao_credito.application.domain.ClienteDomain;
import com.dev.operar_cartao_credito.porters.out.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
@RequiredArgsConstructor

public class ClienteRepositoryImpl implements ClienteRepository {

    private final ClienteJpaRepository clienteJpaRepository;
    private final ClienteMapper clienteMapper;

    @Override
    public ClienteDomain salvar(ClienteDomain clientDomain) {
        return clienteMapper.paraDomain(
                clienteJpaRepository.save(
                        clienteMapper.paraEntity(clientDomain)));
    }

    @Override
    public Boolean buscarUsuarioPorEmail(String email) {
        return clienteJpaRepository.existsByEmail(email);
    }

    @Override
    public Optional<ClienteDomain> buscarUsuarioPorCpf(String cpf) {
        return clienteJpaRepository.findByCpf(cpf)
                .map(clienteMapper::paraDomain);
    }
}
