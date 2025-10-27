package br.com.fiap.ideaslib.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final PasswordEncoder passwordEncoder;

    private final UserRepository userRepository;

    UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse createUser(UserRequest userRequest) {
        var model = userRequest.toModel();
        model.setPassword(passwordEncoder.encode(model.getPassword()));
        var user = userRepository.save(model);
        return UserResponse.fromModel(user);
    }
    
}
