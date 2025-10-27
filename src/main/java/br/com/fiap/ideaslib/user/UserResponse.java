package br.com.fiap.ideaslib.user;

public record UserResponse(Long id, String username, String email) {

    public static UserResponse fromModel(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );
    }
    
}
