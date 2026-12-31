package com.example.ecommerceapplication.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@Table(name = "roles")
@Getter
@Setter
public class Role {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Integer roleId ;
    @ToString.Exclude
    @Enumerated(EnumType.STRING)
    @Column(length = 20 , name = "role_name")
    private AppRole roleName ;

    public Role(AppRole roleName){
        this.roleName = roleName ;
    }
    @ManyToMany(mappedBy = "roles")
    private Set<User> users= new HashSet<>() ;

}
