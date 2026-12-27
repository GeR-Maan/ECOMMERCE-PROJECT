package tms.c42onl.ecommerceproject.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tms.c42onl.ecommerceproject.entity.User;
import tms.c42onl.ecommerceproject.service.CartService;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public String showAllItems(Model model,
                               Authentication authentication) {
        User user = (User)authentication.getPrincipal();
        model.addAttribute("items", cartService.findAll(user.getCart()));
        return "/carts";
    }

    @PostMapping("/add")
    public String addCartItem(@RequestParam("productId") Long id,
                              Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        cartService.addCartItem(id, user);
        return "redirect:/catalog";
    }

    @PostMapping("/delete")
    public String deleteCartItem(@RequestParam("id") Long id,
                                 Authentication authentication) {
        User user = (User)authentication.getPrincipal();
        cartService.deleteCartItem(id, user.getCart().getId());
        return "redirect:/carts";
    }
}
