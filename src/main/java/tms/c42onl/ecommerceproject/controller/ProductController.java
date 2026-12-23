package tms.c42onl.ecommerceproject.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import tms.c42onl.ecommerceproject.dto.ProductCreateForm;
import tms.c42onl.ecommerceproject.service.ProductService;

@Slf4j
@Controller
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;
    private final CategoryDAO categoryDAO;

    public ProductController(ProductService productService,
                             CategoryDAO categoryDAO) {
        this.productService = productService;
        this.categoryDAO = categoryDAO;
    }

    @GetMapping("/new")
    public String showCreateForm(
            @SessionAttribute(name = "currentUserId", required = false)  Long currentUserId, Model model) {
        if (currentUserId == null) {
            return "redirect:/login";
        }
        model.addAttribute("form", new ProductCreateForm());
        model.addAttribute("categories", categoryDAO.findAll());
        return "products/create";
    }

    @PostMapping
    public String createProduct(
            @Valid @ModelAttribute("form") ProductCreateForm form,
            BindingResult bindingResult,
            @SessionAttribute(name = "currentUserId", required = false)  Long currentUserId,
            Model model) {
        if (currentUserId == null) {
            log.debug("Product publication rejected: unauthenticated request");
            return "redirect:/login";
        }

        if (bindingResult.hasErrors()) {
            log.trace("Product form validation failed: errorCount={}", bindingResult.getErrorCount());
            log.debug("Product publication rejected: validation failed, errorCount={}",
                    bindingResult.getErrorCount());
            model.addAttribute("categories", categoryDAO.findAll());
            return "products/create";
        }

        try {
            Long productId = productService.publishProduct(currentUserId, form);
            return "redirect:/products/" + productId;
        } catch (SecurityException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("categories", categoryDAO.findAll());
            return "products/create";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("categories", categoryDAO.findAll());
            return "products/create";
        }
    }
}
