package com.example.ecommerceapplication.security.services;

import com.example.ecommerceapplication.model.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


@Component
@NoArgsConstructor
@Data
public class UserDetailsImpl implements UserDetails {
    private static final long serialVersionUID=1L ;
    private Long id ;
    private String userName ;
    private String email ;
    @JsonIgnore
    private String password ;


    public UserDetailsImpl(String userName
            , String email
            , String password
            , Collection<? extends GrantedAuthority> authorities) {
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.authorities = authorities;
    }

    private Collection<? extends GrantedAuthority> authorities ;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return userName;
    }

    public static UserDetails build(User user){
        List<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getRoleName().name()))
                .collect(Collectors.toList());
        return new UserDetailsImpl(
                user.getUserName() ,
                user.getEmail() ,
                user.getPassword() ,
                authorities
        ) ;
    }

    @Override
    public boolean equals(Object o ){
        if(this==o) return true ;
        if(o==null ||  this.getClass()!=o.getClass()) return false ;
        UserDetailsImpl user = (UserDetailsImpl) o ;
        return Objects.equals(id , user.id) ;
    }
}
