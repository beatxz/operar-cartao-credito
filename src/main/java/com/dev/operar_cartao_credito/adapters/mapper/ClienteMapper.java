package com.dev.operar_cartao_credito.adapters.mapper;

import com.dev.operar_cartao_credito.adapters.in.dto.request.ClienteRequestDTO;
import com.dev.operar_cartao_credito.adapters.in.dto.response.ClienteResponseDTO;
import com.dev.operar_cartao_credito.adapters.out.entities.ClienteEntity;
import com.dev.operar_cartao_credito.application.domain.CartaoDomain;
import com.dev.operar_cartao_credito.application.domain.ClienteDomain;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    ClienteEntity paraEntity(ClienteDomain clienteDomain);
    ClienteDomain paraDomain(ClienteEntity clienteEntity);

    @Mapping(target = "cartao", expression = "java(toCartaoDomain(cliente))")
    ClienteDomain toDomain(ClienteRequestDTO cliente);

    ClienteResponseDTO toResponse(ClienteDomain cliente);

    @Mapping(source = "dataVencimentoFatura", target = "dataVencimentoFatura")
    CartaoDomain toCartaoDomain(ClienteRequestDTO clienteRequestDTO);
}
