package tms.c42onl.ecommerceproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import tms.c42onl.ecommerceproject.service.CartService;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    CartService cartService;

    @GetMapping
    public String showCartsProfile() {
        return "/carts";
    }

    @PostMapping("/add")
    public String createCart() {
        return "redirect:/";
    }

    @PostMapping("/delete")
    public String deleteCart() {
        return "";
    }
}
