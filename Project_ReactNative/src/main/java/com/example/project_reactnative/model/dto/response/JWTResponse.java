package com.example.project_reactnative.model.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Data
@NoArgsConstructor
public class JWTResponse {
    private String email;
    private Collection<? extends GrantedAuthority> authorities;
    private String accessToken;

    public JWTResponse(String email,
                       Collection<? extends GrantedAuthority> authorities,
                       String accessToken) {
        this.email = email;
        this.authorities = authorities;
        this.accessToken = accessToken;
    }
}