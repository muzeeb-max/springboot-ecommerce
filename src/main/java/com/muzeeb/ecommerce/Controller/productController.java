package com.muzeeb.ecommerce.Controller;

import java.util.List;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.muzeeb.ecommerce.Model.product;
import com.muzeeb.ecommerce.Service.productService;

@Controller
public class productController {

    @Autowired
    productService service;
    

    @GetMapping("/products")
    @ResponseBody
    public List<product> getProducts(){
        return service.getProducts();
    }

    @GetMapping("/{id}")
    @ResponseBody
    public product getById(@PathVariable int id){
        return service.getById(id);

    }

    @PostMapping("/products")
    @ResponseBody
    public void addProd(@RequestBody product prod){
        service.addProd(prod);
    }

    @PutMapping("/products")
    @ResponseBody
    public void updateProd(@RequestBody product prod){
        service.updateProd(prod);
    }

    @DeleteMapping("/products/{id}")
    @ResponseBody
    public void deleteProduct(@PathVariable int id){
        service.deleteProduct(id);
    }

}



