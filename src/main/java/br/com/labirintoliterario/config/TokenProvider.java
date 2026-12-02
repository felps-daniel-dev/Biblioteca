package br.com.labirintoliterario.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class TokenProvider {

    // classe sera usada para goerenciar tokens


    @Value("${JWT_EXPIRATION}")
    private long expirationTime;

    @Value("${JWT_SECRET}")
    private String key;


    // gerar token


    // validar token


    //extrair informações do token

}
