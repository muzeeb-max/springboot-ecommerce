package com.muzeeb.ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.muzeeb.ecommerce.Model.cartProduct;
import com.muzeeb.ecommerce.Model.product;

public interface  cartRepo extends JpaRepository<cartProduct,Integer>{
    
}
