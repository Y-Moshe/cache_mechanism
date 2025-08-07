package com.moshe.cache_mechanism.Entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    private Long id;

    private String title;
    private String description;
    private BigDecimal price;
    private Double rating;
    private Integer stock;
    private String category;
    private String brand;

}
