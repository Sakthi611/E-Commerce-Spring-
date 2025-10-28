package com.example.ECommerce.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotNull(message="Name field must be required")
    private String name;

    @NotNull(message="Description must be required")
    private String description;

    @Column(nullable = false)
    @NotBlank(message="Price must be required")
    @PositiveOrZero(message = "Value must be zero or greater than zero")
    private Double price;
    @Column(nullable = false)
    @NotNull(message="Seller must be required")
    private String seller;

    private Double ratings=0.0;
    @NotBlank(message = "Stock must  be required")
    private Integer stock=0;

    private Integer numOfReviews=0;

}
