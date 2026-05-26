package com.interviewprep.service;

import com.interviewprep.entity.User;
import com.interviewprep.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.interviewprep.dto.LoginRequest;
import com.interviewprep.dto.LoginResponse;
import com.interviewprep.security.JwtService;

import java.util.Optional;

import com.interviewprep.dto.RegisterRequest;

@Service
public class AuthService {
    @Autowired
private JwtService jwtService;

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public User registerUser(RegisterRequest request){

       User user = new User();

user.setFullName(request.getFullName());

user.setEmail(request.getEmail());

user.setPassword(
        passwordEncoder.encode(
                request.getPassword()
        )
);

return userRepository.save(user);
    }
    public LoginResponse loginUser(LoginRequest request) {

    Optional<User> optionalUser = userRepository.findByEmail(request.getEmail());

    if (optionalUser.isEmpty()) {
        throw new RuntimeException("User not found");
    }

    User user = optionalUser.get();

    boolean isPasswordCorrect = passwordEncoder.matches(
            request.getPassword(),
            user.getPassword()
    );

    if (!isPasswordCorrect) {
        throw new RuntimeException("Invalid password");
    }

    String token = jwtService.generateToken(user.getEmail());

return new LoginResponse(
        "Login Successful",
        user.getEmail(),
        token
);
}
}