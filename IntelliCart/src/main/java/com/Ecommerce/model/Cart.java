package com.Ecommerce.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Cart {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @OneToOne @JoinColumn(name="customer_id", unique=true, nullable=false) private Customer customer;
    @OneToMany(mappedBy="cart", cascade=CascadeType.ALL, orphanRemoval=true)
    @Builder.Default private List<CartItem> items = new ArrayList<>();
}
