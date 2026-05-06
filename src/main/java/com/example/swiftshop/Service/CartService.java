package com.example.swiftshop.Service;

import com.example.swiftshop.Model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;


@Service
@SessionScope
public class CartService {
    private List <Product> cartItems =  new ArrayList<>();

    public void addToCart(Product product){
        cartItems.add(product);
    }

    public List<Product> getCartItems(){
        return cartItems;
    }

    public double calculateTotal(){
        double total = 0;
        for (Product product : cartItems){
            total += product.getPrice();
        }
        return total;
    }

    public void clearCart(){
        cartItems.clear();
    }


}
