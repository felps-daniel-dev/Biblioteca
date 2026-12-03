package br.com.labirintoliterario.service;


import br.com.labirintoliterario.RoleType;
import br.com.labirintoliterario.config.TokenProvider;
import br.com.labirintoliterario.dto.TokenResponse;
import br.com.labirintoliterario.dto.UsuarioRequestDTO;

import br.com.labirintoliterario.dto.UsuarioRequestLogin;
import br.com.labirintoliterario.entity.RolesEntity;
import br.com.labirintoliterario.entity.Usuario;
import br.com.labirintoliterario.mapper.UsuarioMapper;
import br.com.labirintoliterario.repository.RolesRepository;
import br.com.labirintoliterario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UsuarioMapper usuarioMapper;

    private final UsuarioRepository usuarioRepository;

    private final RolesRepository rolesRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final TokenProvider tokenProvider;

    @Value("${api.security.token.expiration}")
    private long expirationTime;

    public void register(UsuarioRequestDTO dto) throws BadRequestException {


        if (usuarioRepository.findByUsername(dto.username()).isPresent()) {
            throw new BadRequestException("Usuario já cadastrado!");
        }

        RolesEntity role = rolesRepository.findByNome(dto.tipo().toString())
                .orElseGet(() -> rolesRepository.save(RolesEntity.builder()
                        .nome(dto.tipo().toString())
                        .build()));

        Usuario usuario = usuarioMapper.toEntity(dto);
        usuario.setRoles(Set.of(role));
        usuario.setSenha(passwordEncoder.encode(dto.senha()));// aqui vai ser a criptografia das senha
        usuarioRepository.save(usuario);
    }

    public TokenResponse login(UsuarioRequestLogin request) throws Exception {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.username(), request.senha())
            );
            String token = tokenProvider.gerarToken(auth);
            return new TokenResponse(token,expirationTime);
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Credenciais inválidas!");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Ocorreu um erro inesperado!" + e.getMessage());
        }
    }
}
