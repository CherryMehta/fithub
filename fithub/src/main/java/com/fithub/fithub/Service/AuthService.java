package com.fithub.fithub.Service;

import com.fithub.fithub.DTOs.LoginResponseDTO;
import com.fithub.fithub.DTOs.SignupRequestDTO;
import com.fithub.fithub.Model.UserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthRepo authRepo;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private JWTService jwtService;

    public UserInfo register(SignupRequestDTO signupRequestDTO){
        if(authRepo.existsByEmail(signupRequestDTO.getEmail())) {
            System.out.println("Already exist");
            throw new RuntimeException("Email already exist");
        }
        UserInfo user = new UserInfo();
        user.setUser_name(signupRequestDTO.getUser_name());
        user.setEmail(signupRequestDTO.getEmail());
        user.setPassword(encoder.encode(signupRequestDTO.getPassword()));
        user.setRole(signupRequestDTO.getRole());
        return authRepo.save(user);
    }

    public LoginResponseDTO login(LoginRequestDTO user) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail() ,user.getPassword()));

        if(!authentication.isAuthenticated()){
            throw new BadCredentialsException("Invalid credentials");
        }
        UserInfo existingUser = authRepo.findByEmail(user.getEmail());
        String token = jwtService.generateToken(user.getEmail());
        return new LoginResponseDTO(existingUser.getUser_name() , "Bearer " + token , existingUser.getRole());
    }

    public UserInfo getUserByEmail(String email) {
        return authRepo.findByEmail(email);
    }

}
