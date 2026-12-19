package tms.c42onl.ecommerceproject.dao;

import tms.c42onl.ecommerceproject.entity.Product;

import java.util.List;

// TODO: +
public interface ProductSearchDao {
    List<Product> searchByTitleAndCategory (String normalizedTitle, Long categoryId);
}
