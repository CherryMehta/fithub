package com.fithub.fithub.Controller;

import com.fithub.fithub.DTOs.LoginResponseDTO;
import com.fithub.fithub.DTOs.SignupRequestDTO;
import com.fithub.fithub.Model.UserInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RestController
public class AuthController {
    @Autowired
    private AuthService authService;


    @PostMapping("/signup")
    public ResponseEntity<?>signUp(@RequestBody SignupRequestDTO requestDTO) {
        try {
            UserInfo savedUser = authService.register(requestDTO);
            return new ResponseEntity<>(savedUser ,HttpStatus.CREATED);
        }catch(RuntimeException e){
            return  new ResponseEntity<>("Email already exist" ,HttpStatus.CONFLICT);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO user, HttpServletResponse response) {

        LoginResponseDTO responseDTO = authService.login(user);
        String rawToken = responseDTO.getToken().replace("Bearer ", "");

        ResponseCookie cookie = ResponseCookie.from("token", rawToken)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .sameSite("Lax")
                .maxAge(24 * 60 * 60)
                .build();

        response.addHeader("Set-Cookie", cookie.toString());

        return ResponseEntity.ok(new LoginResponseDTO(responseDTO.getUser_name(), "OK" ,responseDTO.getRole()));
    }

    @GetMapping("/me")
    public ResponseEntity<UserInfo> getUser(Authentication authentication){
        String email = authentication.getName();
        UserInfo user = authService.getUserByEmail(email);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletResponse response) {
        ResponseCookie cookie = ResponseCookie.from("token", "")
                .path("/")
                .httpOnly(true)
                .secure(false)
                .sameSite("Lax")
                .maxAge(0)
                .build();

        response.addHeader("Set-Cookie", cookie.toString());

        return ResponseEntity.ok("Logout successful");
    }

}