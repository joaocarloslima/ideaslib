package br.com.fiap.ideaslib.user;

public record UserRequest(String username, String email, String password, String role) {

    public User toModel() {
        return User.builder()
                .username(this.username)
                .email(this.email)
                .password(this.password)
                .role(role)
                .build();
    }

}
