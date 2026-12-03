package br.com.labirintoliterario.dto;

import br.com.labirintoliterario.RoleType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record UsuarioRequestDTO(
        @NotEmpty
        String username,
        @NotEmpty
        String senha,
        @NotNull
        @Enumerated(EnumType.STRING)
        RoleType tipo
) {
}
