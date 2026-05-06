package com.example.swiftshop.Service;

import com.example.swiftshop.Model.Order;
import com.example.swiftshop.Model.OrderItem;
import com.example.swiftshop.Model.Product;
import com.example.swiftshop.Model.User;
import com.example.swiftshop.Repository.OrderRepo;

import com.example.swiftshop.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private ProductRepository productRepo;

    @Transactional
    public void createOrder(User user, List<Product> cartItems, double total) {
        Order order = new Order();
        order.setUsers(user);
        order.setTotalAmmount(total);
        order.setOrderItems(new ArrayList<>());

        for(Product p : cartItems){
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(p);
            item.setPrice(p.getPrice());

            order.addOrderItem(item);

            p.setStock(p.getStock() - 1);
            productRepo.save(p);
        }


        orderRepo.save(order);
     }
}
