package com.example.swiftshop.Repository;

import com.example.swiftshop.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository 
public interface ProductRepository extends JpaRepository<Product, Long> {
}
