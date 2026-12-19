package com.example.ecommerceapplication.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @NotBlank
    @Size(max = 20)
    private String userName ;
    @NotBlank
    @Size(max = 200)
    @Email
    private String email ;
    @NotBlank
    @Size(max = 200)
    private String password  ;



    public User(String userName , String email , String password){
        this.email= email ;
        this.password = password ;
        this.userName = userName ; 
    }


}
