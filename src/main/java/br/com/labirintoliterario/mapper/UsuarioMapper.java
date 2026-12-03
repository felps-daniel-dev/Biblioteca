package br.com.labirintoliterario.mapper;

import br.com.labirintoliterario.dto.UsuarioRequestDTO;
import br.com.labirintoliterario.entity.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    Usuario toEntity(UsuarioRequestDTO request);
}
