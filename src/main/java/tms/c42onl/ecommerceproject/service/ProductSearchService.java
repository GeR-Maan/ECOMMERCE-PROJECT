package tms.c42onl.ecommerceproject.service;

import java.util.List;
import tms.c42onl.ecommerceproject.entity.Product;
// TODO: +
public interface ProductSearchService {
    List<Product> searchProducts(String rawSearchQuery, Long categoryId);
}
