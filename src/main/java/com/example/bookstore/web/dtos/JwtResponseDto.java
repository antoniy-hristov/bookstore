package com.example.bookstore.web.dtos;

public class JwtResponseDto {
    private String jwtToken;
    private String expiration;

    public JwtResponseDto(String jwtToken, String expiration) {
        this.jwtToken = jwtToken;
        this.expiration = expiration;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public String getExpiration() {
        return expiration;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    public void setExpiration(String expiration) {
        this.expiration = expiration;
    }
}
