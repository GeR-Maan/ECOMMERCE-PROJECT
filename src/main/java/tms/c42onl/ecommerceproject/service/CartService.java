package tms.c42onl.ecommerceproject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import tms.c42onl.ecommerceproject.dao.CartDAO;

@Service
public class CartService {

    @Autowired
    CartDAO cartDAO;

    public String showCartsProfile() {
        return "/carts";
    }

    public String createCart() {
        return "redirect:/";
    }

    public String deleteCart() {
        return "";
    }

}
