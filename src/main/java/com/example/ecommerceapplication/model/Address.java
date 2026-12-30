package com.example.ecommerceapplication.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "addresses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "address_id")
    private Long addressId ;

    @NotBlank
    @Size(min = 5 , message = "Street name must be at least 5 characters ")
    private String street ;
    @NotBlank
    @Size(min = 10 , message = "Building name must be at least 10 characters")
    private String buildingName ;

    @NotBlank
    @Size(min = 4 , message = "city name must be at least 4 characters")
    private String city ;

    @NotBlank
    @Size(min = 2, message = "country name must be at least 2 characters")
    private String country ;

    @NotBlank
    @Size(min = 6, message = "pincode name must be at least 2 characters")
    private String pincode;


    @ToString.Exclude
    @ManyToMany(mappedBy = "addresses")
    private Set<User> users  = new HashSet<>() ;

    public Address(String city, String street, String buildingName, String country, String pincode) {
        this.city = city;
        this.street = street;
        this.buildingName = buildingName;
        this.country = country;
        this.pincode = pincode;
    }
}
