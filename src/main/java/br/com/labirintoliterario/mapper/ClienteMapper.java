package br.com.labirintoliterario.mapper;

import br.com.labirintoliterario.dto.ClienteResponseDTO;
import br.com.labirintoliterario.entity.Cliente;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteMapper {

    List<ClienteResponseDTO> toResponseList(List<Cliente> clientes);
}
