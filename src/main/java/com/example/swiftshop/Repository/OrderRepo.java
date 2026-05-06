package com.example.swiftshop.Repository;
import com.example.swiftshop.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
    public interface OrderRepo extends JpaRepository<Order, Long> {

}

