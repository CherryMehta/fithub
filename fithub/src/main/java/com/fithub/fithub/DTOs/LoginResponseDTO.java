package com.fithub.fithub.DTOs;

import com.fithub.fithub.Model.Role;

public class LoginResponseDTO {


    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public LoginResponseDTO(String userName, String token , Role role) {
        user_name = userName;
        this.token = token;
        this.role = role;
    }
    private String user_name;

    public String getUser_name() {
        return user_name;
    }

    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }
    private Role role;

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    private String token;
}