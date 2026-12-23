package tms.c42onl.ecommerceproject.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import tms.c42onl.ecommerceproject.entity.Product;

import java.util.Optional;

@Repository
public class ProductDao {
    @PersistenceContext
    private EntityManager entityManager;

    public Product save(Product product){
        entityManager.persist(product);
        return product;
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Product.class, id));
    }
}
