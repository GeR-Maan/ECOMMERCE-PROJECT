package tms.c42onl.ecommerceproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tms.c42onl.ecommerceproject.entity.Product;
import tms.c42onl.ecommerceproject.service.CategoryService;

import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String findAll(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "categories";
    }

    @GetMapping("/{categoryId}/products")
    public String findProductsById(@PathVariable Long categoryId,
                                   @RequestParam(value = "title", required = false) String title,
                                   Model model) {
        List<Product> products = categoryService.findProductsByCategoryIdAndTitle(title, categoryId);
        model.addAttribute("products",  products);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("title", title);
        return "";
    }


}
