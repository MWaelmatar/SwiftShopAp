package com.example.swiftshop.Repository;

import com.example.swiftshop.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {

    User findByUsername(String username);
}



