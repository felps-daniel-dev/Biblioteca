package br.com.labirintoliterario.dto;

import jakarta.validation.constraints.NotEmpty;

public record UsuarioRequestLogin(
        @NotEmpty
        String username,
        @NotEmpty
        String senha
) {
}
