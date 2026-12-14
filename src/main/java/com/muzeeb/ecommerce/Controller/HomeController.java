package com.muzeeb.ecommerce.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import com.muzeeb.ecommerce.Service.productService;



@Controller
public class HomeController {

    @Autowired
    productService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", service.getProducts());
        return "index";
    }
}