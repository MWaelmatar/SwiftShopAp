package com.example.swiftshop.Model;

import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User users;

    @OneToMany(mappedBy = "order" , cascade = CascadeType.ALL)
    private List <OrderItem> orderItems;

    private double totalAmmount;

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public User getUsers(){
        return users;
    }
    public void setUsers(User users){
        this.users = users;
    }
    public List <OrderItem> getOrderItems(){
        return orderItems;
    }
    public void setOrderItems(List<OrderItem> orderItems){
        this.orderItems = orderItems;
    }

    public double getTotalAmmount(){
        return totalAmmount;
    }
    public void setTotalAmmount(double totalAmmount){
        this.totalAmmount = totalAmmount;
    }

    public void addOrderItem(OrderItem item) {
        orderItems.add(item);
        item.setOrder(this);
    }


}
