package com.example.swiftshop.Controller;
import com.example.swiftshop.Model.Product;
import com.example.swiftshop.Model.User;
import com.example.swiftshop.Repository.ProductRepository;
import com.example.swiftshop.Repository.UserRepo;
import com.example.swiftshop.Service.CartService;
import com.example.swiftshop.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OrderCon {
    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepo userRepo;

    @GetMapping("/cart")
    public String cart(Model model) {
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("total", cartService.calculateTotal());
        return "cart";
    }

    @PostMapping("/cart/add/{id}")
    public String cartAdd(@PathVariable Long id) {
        Product product = productRepository.findById(id).get();
        if (product != null && product.getStock() > 0) {
            cartService.addToCart(product);
        }
        return "redirect:/products";
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam String username) {
        if (cartService.getCartItems().isEmpty()) {
            return "redirect:/cart";
        }
        User user = userRepo.findByUsername(username);
        if (user != null) {
            orderService.createOrder(user, cartService.getCartItems(), cartService.calculateTotal());
            cartService.clearCart();
            return "redirect:/order-success";
        }
        return "redirect:/login";
    }

    @GetMapping("/order-success")
    public String orderSuccess(){
        return "OrderSuccess";
    }

}
