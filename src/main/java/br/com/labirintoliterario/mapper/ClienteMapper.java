package br.com.labirintoliterario.mapper;

import br.com.labirintoliterario.dto.ClienteRequestDTO;
import br.com.labirintoliterario.dto.ClienteResponseDTO;
import br.com.labirintoliterario.entity.Cliente;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    Cliente toEntity(ClienteRequestDTO request);

    ClienteResponseDTO toResponse(Cliente cliente);

    List<ClienteResponseDTO> toResponseList(List<Cliente> clientes);
}
