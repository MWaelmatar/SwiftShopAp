package com.example.swiftshop.Service;

import com.example.swiftshop.Model.Product;
import com.example.swiftshop.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service 
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts(){

        return productRepository.findAll();
    }

    public void saveProduct(Product product){

        productRepository.save(product);
    }

    public void insertProduct(Product product) {
        if (productRepository.count() == 0) {
            System.out.println("The database is empty");

            productRepository.save(new Product("Wireless Gaming Mouse", "Fast and reliable 10000 DPI", 25.50,15,"/Images/2.png"));
            productRepository.save(new Product("Mechanical Keyboard", "RGB Clicky switches", 45.00,10,"/Images/1.png"));
            productRepository.save(new Product("24-inch HD Monitor", "1080p clear screen 144Hz", 120.00,5,"/Images/3.png"));

        }
    }
}

