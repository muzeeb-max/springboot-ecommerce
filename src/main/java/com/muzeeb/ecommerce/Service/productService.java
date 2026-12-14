package com.muzeeb.ecommerce.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;

import com.muzeeb.ecommerce.Model.product;
import com.muzeeb.ecommerce.Repository.productRepo;


@Service
public class productService {

    @Autowired
    productRepo repo;
    

    public List<product> getProducts(){
        return repo.findAll();
    }
    
    public product getById(int id){

        return repo.findById(id).get();

    }

    public void addProd(product prod){
        repo.save(prod);
    }
    public void updateProd(product prod){
        repo.save(prod);
    }
    public void deleteProduct(int id){
        
        repo.deleteById(id);
    }

    
}
