package com.example.ecommerceapplication.PayLoad.Request;

import com.example.ecommerceapplication.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;
@Data

public class SignUpRequest {
    @NotBlank
    @Size(min = 5 , max = 50)
    private String userName ;
    @NotBlank
    @Email
    private String email ;
    private Set<String> roles ;
    @NotBlank
    @Size(min = 5 , max = 50)
    private String password ;
}
