package tms.c42onl.ecommerceproject.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.entity.Category;
import tms.c42onl.ecommerceproject.entity.Product;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class CategoryDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    public List<Product> findProductsByCategoryId(Long id) {
        return getSession()
                .createQuery("SELECT p FROM Product p WHERE p.category.id = :categoryId", Product.class)
                .setParameter("categoryId", id)
                .getResultList();
    }

    public List<Product> findProductsByCategoryIdAndTitle(String title, Long idCategory) {
        return getSession()
                .createQuery("select p from Product p WHERE p.category.id = :idCategory and lower(p.title)" +
                        " LIKE lower(concat('%', :title, '%') )", Product.class)
                .setParameter("idCategory", idCategory)
                .setParameter("title", title)
                .getResultList();
    }

    public List<Category> findAll() {
        return getSession()
                .createQuery("from Category", Category.class)
                .getResultList();
    }

    public Optional<Category> findById(Long id) {
        return Optional.ofNullable(getSession().find(Category.class, id));
    }
}
