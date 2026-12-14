package com.muzeeb.ecommerce.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import com.muzeeb.ecommerce.Model.cartProduct;
import com.muzeeb.ecommerce.Model.product;
import com.muzeeb.ecommerce.Service.cartService;
import org.springframework.ui.Model;


@Controller
public class cartController {

    @Autowired
    cartService service;
    @GetMapping("/cart")
    public String goToCart(Model model){
        model.addAttribute("cartProducts",service.getProducts());
        return "cart.html";
    }
    //Add Cart Items

    @PostMapping("/cart")
    @ResponseBody
    public void addToCart(@RequestBody Map<String, Integer> body) {
        service.addToCart(body.get("productId"));
    }
    @GetMapping("/cart/items")
    @ResponseBody
    public List<cartProduct> get(){
        return service.getProducts();
    }

    @DeleteMapping("/cart/{id}")
    @ResponseBody
    public void deleteProd(@PathVariable int id){
        service.deleteProd(id);
    }
}
