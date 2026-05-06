package com.example.swiftshop.Controller;
import com.example.swiftshop.Model.Order;
import com.example.swiftshop.Model.OrderItem;
import com.example.swiftshop.Model.Product;
import com.example.swiftshop.Model.User;
import com.example.swiftshop.Repository.OrderRepo;
import com.example.swiftshop.Repository.ProductRepository;
import com.example.swiftshop.Repository.UserRepo;
import com.example.swiftshop.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.server.servlet.Session;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;


@Controller
public class UserCon {

    @Autowired
    private UserService userService;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private OrderRepo orderRepo;
    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/register")

    public String showRegisterPage(Model model) {

        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")

    public String handleRegister(@Valid @ModelAttribute User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "register";
        }
        boolean success = userService.register(user);
        if (success) {
            return "redirect:/login";
        } else {
            model.addAttribute("error", "Database connection error. Please try again.");
            return "register";
        }

    }

    @GetMapping("/login")
    public String showLoginpage(Model model) {

        model.addAttribute("error", null);
        return "Login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, @RequestParam String password, @RequestParam String role, Model model) {

        if ("ADMIN".equals(role)) {
            if ("admin".equals(username) && "admin".equals(password)) {
                return "redirect:/AdminDashboard";
            } else {
                model.addAttribute("error", "Invalid credentials");
                return "Login";
            }
        } else if ("CUSTOMER".equals(role)) {
            if ("admin".equals(username)) {
                model.addAttribute("error", "Admin cannot enter as cutomer");
                return "Login";
            }
        }
        if (userService.Login(username, password)) {
            return "redirect:/products";
        }
        model.addAttribute("error", "Invalid Username or Password");
        return "Login";
    }

    @GetMapping("/AdminDashboard")
    public String ShowAdminDashboard(Model model) {
        model.addAttribute("user", userRepo.findAll());
        model.addAttribute("orders", orderRepo.findAll());
        model.addAttribute("products", productRepository.findAll());

        double totalRevenue = 0;
        List<Order> orders = orderRepo.findAll();
        for (Order order : orders) {
            totalRevenue += order.getTotalAmmount();

        }
        model.addAttribute("revenue", totalRevenue);
        return "AdminDashboard";
    }

}




