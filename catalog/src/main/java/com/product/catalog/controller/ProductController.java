package com.product.catalog.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.product.catalog.entity.Products;
import com.product.catalog.service.ProductService;

@Controller
public class ProductController {

    @Autowired
    ProductService productService;

    // Main page
    @GetMapping("/info")
    public String infoPage() {
        return "info";
    }

    // Show add product form
    @GetMapping("/add-form")
    public String addForm(Model model) {
        model.addAttribute("product", new Products());
        return "add-product";
    }

    // Handle form submission
    @PostMapping("/add-product")
    public String addProduct(@ModelAttribute Products product) {
        productService.saveProduct(product);
        return "redirect:/info";
    }

    // Show all products
    @GetMapping("/display-product")
    public String displayProduct(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "display-product";
    }
}
