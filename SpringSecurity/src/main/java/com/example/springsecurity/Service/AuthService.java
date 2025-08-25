package com.example.springsecurity.Service;

import com.example.springsecurity.API.ApiException;
import com.example.springsecurity.Model.User;
import com.example.springsecurity.Repository.AuthRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthRepository authRepository;


    public void userRegistration(User user) {
        user.setRole("USER");
        String hash = new BCryptPasswordEncoder().encode(user.getPassword());
        user.setPassword(hash);
        authRepository.save(user);
    }

    public List<User> findAllUsers() {
        return authRepository.findAll();
    }

    public void updateUser(Integer id, User user) {
        User oldUser = authRepository.findUserById(id);
        if (oldUser == null) {
            throw new ApiException("User not found");
        }
        oldUser.setUsername(user.getUsername());
        String hash = new BCryptPasswordEncoder().encode(user.getPassword());
        oldUser.setPassword(hash);
        authRepository.save(oldUser);
    }

    public void deleteUser(Integer id) {
        User oldUser = authRepository.findUserById(id);
        if (oldUser == null) {
            throw new ApiException("User not found");
        }
        authRepository.deleteById(id);
    }

}
