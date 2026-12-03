package br.com.labirintoliterario.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TokenResponse{

    private String token;
    private long expiration;

}
