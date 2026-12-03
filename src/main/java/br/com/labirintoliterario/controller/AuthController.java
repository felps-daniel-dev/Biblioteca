package br.com.labirintoliterario.controller;


import br.com.labirintoliterario.dto.TokenResponse;
import br.com.labirintoliterario.dto.UsuarioRequestDTO;
import br.com.labirintoliterario.dto.UsuarioRequestLogin;
import br.com.labirintoliterario.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public void register(@RequestBody @Valid UsuarioRequestDTO request) throws Exception{
        authenticationService.register(request);
    }

    @PostMapping("/login")
    public TokenResponse login(@RequestBody @Valid UsuarioRequestLogin request) throws Exception{
        return authenticationService.login(request);
    }
}
