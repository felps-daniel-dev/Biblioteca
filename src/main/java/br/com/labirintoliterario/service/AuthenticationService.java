package br.com.labirintoliterario.service;


import br.com.labirintoliterario.RoleType;
import br.com.labirintoliterario.dto.UsuarioRequestDTO;

import br.com.labirintoliterario.entity.RolesEntity;
import br.com.labirintoliterario.entity.Usuario;
import br.com.labirintoliterario.mapper.UsuarioMapper;
import br.com.labirintoliterario.repository.RolesRepository;
import br.com.labirintoliterario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UsuarioMapper usuarioMapper;

    private final UsuarioRepository usuarioRepository;

    private final RolesRepository rolesRepository

    public void newUser(UsuarioRequestDTO dto) throws BadRequestException{

        if (usuarioRepository.findByUsername(dto.username()).isPresent()){
            throw new BadRequestException("Usuario já cadastrado!");
        }

        RolesEntity role = rolesRepository.findByNome(RoleType.ADMIN.name())
                .orElseGet(() -> rolesRepository.save(RolesEntity.builder()
                        .nome(RoleType.ADMIN.name())
                        .build()));

        Usuario usuario = usuarioMapper.toEntity(dto);
        usuario.setRoles(Set.of(role));
        //usuario.setSenha();  criptografar senha
        usuarioRepository.save(usuario);
    }
}
