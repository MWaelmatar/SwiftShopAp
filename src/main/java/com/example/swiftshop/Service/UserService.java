package com.example.swiftshop.Service;

import com.example.swiftshop.Model.User;
import com.example.swiftshop.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userrepo;

    public boolean register(User u) {
        if (u.getRole() == null || u.getRole().isEmpty()) {
            u.setRole("CUSTOMER");

        }
        userrepo.save(u);
        return true;
}
    public boolean Login(String username, String password){

        try{
            User u = userrepo.findByUsername(username);
            if (u != null && u.getPassword().equals(password)) {
                return true;
            }
        }
        catch (Exception e){
            System.out.println("Login error: " + e.getMessage());
        }
        return false;
    }
}

