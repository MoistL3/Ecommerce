package com.example.ecommerceapplication.controller;

import com.example.ecommerceapplication.PayLoad.Request.LoginRequest;
import com.example.ecommerceapplication.PayLoad.Request.SignUpRequest;
import com.example.ecommerceapplication.PayLoad.Response.ApiResponse;
import com.example.ecommerceapplication.PayLoad.Response.LoginResponse;
import com.example.ecommerceapplication.Repository.RoleRepository;
import com.example.ecommerceapplication.Repository.UserRepository;
import com.example.ecommerceapplication.model.AppRole;
import com.example.ecommerceapplication.model.Role;
import com.example.ecommerceapplication.model.User;
import com.example.ecommerceapplication.security.JwtUtils;
import com.example.ecommerceapplication.security.services.UserDetailsImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;
import java.util.stream.Collectors;

public class AuthController {
    private JwtUtils jwtUtils ;
    private AuthenticationManager authenticationManager ;
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder ;
    private RoleRepository roleRepository ;

    public AuthController(JwtUtils jwtUtils
            , AuthenticationManager authenticationManager
            ,UserRepository userRepository
            ,PasswordEncoder passwordEncoder
            ,RoleRepository roleRepository){
        this.jwtUtils = jwtUtils ;
        this.authenticationManager = authenticationManager ;
        this.userRepository = userRepository ;
        this.passwordEncoder = passwordEncoder ;
        this.roleRepository = roleRepository ;
    }


    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest){
        Authentication authentication ;
        try{
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUserName() , loginRequest.getPassword()
                    )
            );
        } catch (AuthenticationException e) {
            Map<String , Object> map = new HashMap<>() ;
            map.put("message" , "Bad credentials") ;
            map.put("status",false) ;
            return new ResponseEntity<Object>(map , HttpStatus.NOT_FOUND) ;
        }
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal() ;
        String jwtToken = jwtUtils.generateTokenFromUserName(userDetails);

        List<String> roles = userDetails.getAuthorities().stream()
                .map(item->item.getAuthority())
                .collect(Collectors.toList()) ;

        LoginResponse loginResponse = new LoginResponse(userDetails.getId() ,jwtToken ,userDetails.getUsername() , roles );
        return ResponseEntity.ok(loginResponse) ;

    }
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignUpRequest request){
            if(userRepository.existsByUserName(request.getUserName())){
                return ResponseEntity
                        .badRequest()
                        .body(new ApiResponse<>(false , "Username already taken" , null));


            }
            if(userRepository.existsByEmail(request.getEmail())){
            return ResponseEntity
                    .badRequest()
                    .body(new ApiResponse<>(false , "Email already registered" , null));


            }
            User user = new User(
                    request.getUserName() ,
                    request.getEmail() ,
                    passwordEncoder.encode(request.getPassword())
            ) ;

        Set<String> strRoles = request.getRoles() ;
        Set<Role> roles = new HashSet<>() ;

        if(strRoles == null) {
            Role userRole = roleRepository.findByRoleName(AppRole.ROLE_USER)
                    .orElseThrow(()->new RuntimeException("Error : role is not found"));
            roles.add(userRole );
        }else{
            strRoles.forEach(role->{
                    switch (role){
                        case "admin":
                            Role adminRole = roleRepository.findByRoleName(AppRole.ROLE_ADMIN)
                                    .orElseThrow(()->new RuntimeException("Error : role is not found"));
                            roles.add(adminRole) ;
                            break;
                        case "seller":
                            Role sellerRole = roleRepository.findByRoleName(AppRole.ROLE_SELLER)
                                    .orElseThrow(()->new RuntimeException("Error : role is not found"));
                            break;
                        default:
                    }});
        }


    }
}
