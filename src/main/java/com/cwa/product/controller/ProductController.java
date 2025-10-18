package com.cwa.product.controller;

import com.cwa.product.model.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ProductController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("message", "Welcome to the Product Management App!");
        model.addAttribute("displayButton", true);

        var products = List.of(
                new Product("IPhone 17", 1500.0),
                new Product("MacBook Pro", 3500.0),
                new Product("IPad Air", 1200.0)
        );
        model.addAttribute("products", products);
        return "index";
    }
}
