package com.cwa.product.controller;

import com.cwa.product.model.Product;
import com.cwa.product.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Objects;

@Controller
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/products")
    public String products(Model model) {

        model.addAttribute("products", productRepository.findAll());
        return "product/list";
    }

    @GetMapping("/products/{id}")
    public String product(@PathVariable Long id, Model model) {
        var product = productRepository.findById(id).orElse(null);

        if (Objects.isNull(product)) {
            model.addAttribute("error", "Product not found");
        }
        model.addAttribute("product", product);
        return "product/details";
    }

    @GetMapping("/products/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new Product());
        return "product/new";
    }

    @PostMapping("/products")
    public String saveProduct(
            @Valid @ModelAttribute("product") Product product,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("error", "Invalid product");
            return "product/new";
        }
        productRepository.save(product);
        return "redirect:/products";
    }
}
