package com.muzeeb.ecommerce.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.muzeeb.ecommerce.Model.cartProduct;
import com.muzeeb.ecommerce.Model.product;
import com.muzeeb.ecommerce.Repository.cartRepo;
import com.muzeeb.ecommerce.Repository.productRepo;

@Service
public class cartService {
    @Autowired
    private productRepo productRepo;

    @Autowired
    private cartRepo cartRepo;

    public void addToCart(int prodId){
        product p = productRepo.findById(prodId).get();
        cartProduct cp = new cartProduct();
        cp.setProductId(p.getProductId());
        cp.setProductName(p.getProductName());
        cp.setPrice(p.getPrice());
        cp.setRating(p.getRating());
        cp.setImage(p.getImage());
        cartRepo.save(cp);
    }
    // public List<product> getProducts(){
    //     return repo.findAll();
    // }
    public List<cartProduct> getProducts(){
        return cartRepo.findAll();
    }
    public void deleteProd(int id){
        cartRepo.deleteById(id);
    }

    
}
