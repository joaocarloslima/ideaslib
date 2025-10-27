package br.com.fiap.ideaslib.security;

public record TokenResponse(String token, String username, String role) {
}
