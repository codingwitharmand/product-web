package com.cwa.product.controller;

import com.cwa.product.model.Product;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.thymeleaf.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Controller
public class ProductController {

    private final List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(1L,"IPhone 17", "Latest phone of Apple", 1500.0),
            new Product(2L,"Samsung Galaxy S24", "Latest phone of Samsung", 1200.0),
            new Product(3L,"Google Pixel 10", "Latest phone of Google", 1000.0)
    ));

    @GetMapping("/products")
    public String products(Model model) {

        model.addAttribute("products", products);
        return "product/list";
    }

    @GetMapping("/products/{id}")
    public String product(@PathVariable Long id, Model model) {
        var product = products.stream()
                .filter(p -> StringUtils.equals(p.getId(), id))
                .findFirst()
                .orElse(null);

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
        product.setId(products.size() + 1L);
        products.add(product);
        return "redirect:/products";
    }

    @GetMapping("/server-error")
    public String serverError() {
        throw new RuntimeException("Something went wrong");
    }
}
