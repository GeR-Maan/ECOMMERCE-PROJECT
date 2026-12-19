package tms.c42onl.ecommerceproject.controller;

import tms.c42onl.ecommerceproject.entity.Product;
import tms.c42onl.ecommerceproject.service.ProductSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

// TODO: +

@Controller
public class ProductSearchController {
    private final ProductSearchService productSearchService;

    @Autowired
    public ProductSearchController(ProductSearchService productSearchService) {
        this.productSearchService = productSearchService;
    }

    // главная страница, на которую приходит GET-запрос с параметрами поиска  GET /?search=iphone&categoryId=1
    @GetMapping("/")
    public String showCatalogWithSearch(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "categoryId", required = false) Long categoryId, Model model) {

        List<Product> products = productSearchService.searchProducts(search, categoryId);

        // проверка - вводил ли пользователь текст (для показа сообщение "Ничего не найдено")
        boolean isSearchActive = (search != null && !search.isBlank());

        // данные в HTML
        model.addAttribute("products", products);
        model.addAttribute("searchQuery", isSearchActive ? search.trim() : "");
        model.addAttribute("isSearchActive", isSearchActive);

        return "catalog";
    }

    //    Страница категории TMS-49 GET /categories/1/products?title=iphone
    @GetMapping("/categories/{categoryId}/products")
    public String showCategoryWithSearch(
            // ID из пути URL
            @PathVariable("categoryId") Long categoryId,
            // текст поиска из параметра ?title=
            @RequestParam(name = "title", required = false) String title,Model model) {
        List<Product> products = productSearchService.searchProducts(title,categoryId);

        boolean isSearchActive = (title != null && !title.isBlank());

        model.addAttribute("products", products);
        model.addAttribute("searchQuery", isSearchActive ? title.trim() : "");
        model.addAttribute("isSearchActive", isSearchActive);

        // выпадающий список - выбранная категорию
        model.addAttribute("selectedCategoryId", categoryId);
        return "catalog";
    }


}
