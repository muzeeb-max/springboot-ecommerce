package com.muzeeb.ecommerce.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class cartProduct {
    
    private String productName;
    @Id
    private int    productId;
    private int price;
    private double rating;
    private String image;


}
