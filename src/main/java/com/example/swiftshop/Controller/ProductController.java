package com.example.swiftshop.Controller;

import com.example.swiftshop.Model.Product;
import com.example.swiftshop.Service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller 
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public String showProductsList(Model model) {
        productService.insertProduct(new Product());

        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products); 
        return "Products";


    }
}
