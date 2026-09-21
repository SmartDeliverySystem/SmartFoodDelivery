package service;

import repository.UserRepository;

public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean login(String email, String password) {
        if (email == null || password == null || email.isBlank() || password.isBlank()) {
            return false;
        }
        String savedPassword = userRepository.getPasswordByEmail(email);
        return savedPassword != null && savedPassword.equals(password);
    }
}