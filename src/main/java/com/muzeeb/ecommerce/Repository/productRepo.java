package com.muzeeb.ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.muzeeb.ecommerce.Model.product;

public interface productRepo extends JpaRepository<product,Integer>{

}
