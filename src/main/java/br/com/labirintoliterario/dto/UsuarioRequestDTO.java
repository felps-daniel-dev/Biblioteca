package br.com.labirintoliterario.dto;

import br.com.labirintoliterario.RoleType;

public record UsuarioRequestDTO(
        String username,
        String senha,
        RoleType tipo
) {
}
