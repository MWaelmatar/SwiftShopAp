package com.example.swiftshop.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "OrderItems")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private double price;

    public Long getId(){

        return id;
    }
    public void setId(Long id){

        this.id = id;
    }

    public Order getOrder() {

        return order;
    }
    public void setOrder(Order order) {

        this.order = order;
    }
    public Product getProduct() {

        return product;
    }
    public void setProduct(Product product) {

        this.product = product;
    }
    public double getPrice() {

        return price;
    }
    public void setPrice(double price) {

        this.price = price;
    }
}
