package com.example.spring_boot.service;

import com.example.spring_boot.model.User;
import com.example.spring_boot.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // Generate userCode: 0001, 0002...
    private String generateUserCode() {
        Optional<String> maxCodeOpt = userRepository.findMaxUserCode();
        int nextCode = maxCodeOpt.map(code -> Integer.parseInt(code))
                .orElse(0) + 1;
        return String.format("%04d", nextCode);
    }

    public User createUser(User user) {
        user.setUserCode(generateUserCode());
        return userRepository.save(user);
    }

    public Optional<User> getUser(Long id) {
        return userRepository.findById(id);
    }

    public User updateUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public boolean login(String userCode, String password) {
        return userRepository.findByUserCode(userCode)
                .map(u -> u.getPassword().equals(password))
                .orElse(false);
    }

    @Transactional
    public boolean changePassword(String userCode, String oldPassword, String newPassword) {
        Optional<User> userOpt = userRepository.findByUserCode(userCode);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPassword().equals(oldPassword)) {
                user.setPassword(newPassword);
                return true;
            }
        }
        return false;
    }
}
