package com.Ecommerce.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Product {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String name;
    @Column(length=1500) private String description;
    @NotNull @DecimalMin("0.01") private BigDecimal price;
    @Min(0) private int stock;
    private String imageUrl;
    @ManyToMany @JoinTable(name="product_categories",
      joinColumns=@JoinColumn(name="product_id"), inverseJoinColumns=@JoinColumn(name="category_id"))
    @Builder.Default private Set<Category> categories = new HashSet<>();
}
