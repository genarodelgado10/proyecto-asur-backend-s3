package manosunidasuy.proyectoasurs3.dto.auth;

import lombok.Getter;

@Getter
public class AuthResponse {
    private String token;

    public AuthResponse(String token){
        this.token = token;
    }
}
