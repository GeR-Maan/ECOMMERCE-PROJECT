package tms.c42onl.ecommerceproject.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.dao.ProductDao;
import tms.c42onl.ecommerceproject.dto.ProductCreateForm;
import tms.c42onl.ecommerceproject.entity.Product;

import java.nio.file.AccessDeniedException;

@Slf4j
@Service
@Transactional
public class ProductService {
    private final ProductDao productDao;
    private final UserDao userDao;
    private final CategoryDAO categoryDAO;

    public ProductService(ProductDao productDao,
                          UserDao userDao,
                          CategoryDAO categoryDAO) {
        this.productDao = productDao;
        this.userDao = userDao;
        this.categoryDAO = categoryDAO;
    }

    public Long publishProduct(Long currentUserId, ProductCreateForm form) {
        log.trace("Start publishing product: userId={}, categoryId={}", currentUserId, form.getCategoryId());

        User seller = userDao.findById(currentUserId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        log.trace("Loaded user for role check: userId={}, role={}", seller.getId(), seller.getRole());
        if (seller.getRole() != Role.SELLER) {
            log.debug("Product publication rejected: userId={} is not SELLER", currentUserId);
            throw new AccessDeniedException("Только продавец может публиковать товары");
        }

        Category category = categoryDAO.findById(form.getCategoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));

        log.trace("Validated category link: categoryId={}", category.getId());

        Product product = new Product();
        product.setTitle(form.getTitle().trim());
        product.setDescription(form.getDescription());
        product.setPrice(form.getPrice());
        product.setSeller(seller);
        product.setCategory(category);

        Product saved = productDao.save(product);
        log.trace("Persisted product via Hibernate: productId={}", saved.getId());
        log.debug("Product published: productId={}, sellerId={}, categoryId={}",
                saved.getId(), seller.getId(), category.getId());

        return saved.getId();
    }

}
