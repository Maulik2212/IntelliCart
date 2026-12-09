package com.Ecommerce.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="customers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Customer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String fullName;
    @Email @Column(unique=true, nullable=false) private String email;
    @NotBlank private String phone;
    @Embedded private Address address;
    @OneToOne(mappedBy="customer", cascade=CascadeType.ALL) @JsonIgnore private Cart cart;
    @OneToMany(mappedBy="customer") @JsonIgnore private List<CustomerOrder> orders = new ArrayList<>();
}
