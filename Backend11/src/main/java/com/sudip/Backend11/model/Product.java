package com.sudip.Backend11.model;



import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "Product")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String description;
    private String brand;
    private String category;

    private BigDecimal price;

    private LocalDate releaseDate;

    private Boolean available;

    private Integer stockQuantity;

    private String imageName;
    private String imageType;

    @Lob
    private byte[] imageData;
}
