package com.example.ecommerceapplication.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "users" ,
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "user_name") ,
        @UniqueConstraint(columnNames = "email")
    })
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long userId ;
    @NotBlank
    @Size(max = 20)
    @Column(name = "user_name")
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

    @Getter
    @Setter
    @ManyToMany(cascade = {CascadeType.MERGE , CascadeType.MERGE} ,
    fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id") ,
            inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new HashSet<>() ;

    @ToString.Exclude
    @OneToMany(mappedBy = "user",
    cascade = {CascadeType.MERGE , CascadeType.PERSIST},
    orphanRemoval = true)
    private Set<Product> products = new HashSet<>() ;

    @Getter
    @ManyToMany
    @JoinTable(name = "users_addresses",
    joinColumns = @JoinColumn(name = "user_id"),
    inverseJoinColumns = @JoinColumn(name = "address_id"))
    private Set<Address> addresses= new HashSet<>() ;


}
