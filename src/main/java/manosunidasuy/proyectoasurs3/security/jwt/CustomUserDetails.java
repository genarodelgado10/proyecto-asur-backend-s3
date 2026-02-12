package manosunidasuy.proyectoasurs3.security.jwt;

import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@Data
public class CustomUserDetails implements UserDetails {
    private final String correo;
    private final String password;
    private final Collection<? extends GrantedAuthority> authorities; //Roles o permisos

    public CustomUserDetails(String correo, String password, Collection<? extends GrantedAuthority> authorities){
        this.correo = correo;
        this.password = password;
        this.authorities = authorities;
    }
    @Override
    public String getUsername(){
        return correo;
    }
    @Override
    public String getPassword(){
        return password;
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(){
        return authorities;
    }

    @Override
    public boolean isAccountNonExpired(){
        return true;
    }
    @Override
    public boolean isAccountNonLocked(){
        return true;
    }
    @Override
    public boolean isCredentialsNonExpired(){
        return true;
    }
    @Override
    public boolean isEnabled(){
        return true;
    }

}
