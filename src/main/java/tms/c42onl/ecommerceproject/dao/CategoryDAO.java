package tms.c42onl.ecommerceproject.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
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

    public List<Product> findProductsByTitle(String title) {
        return getSession()
                .createQuery("select p from Product p where lower(p.title) LIKE lower(concat('%', :title, '%'))",
                        Product.class)
                .setParameter("title", title)
                .getResultList();
    }

    public List<Product> findProductsByCategoryIdAndTitle(String title, Long idCategory) {

        String hql = "SELECT p FROM Product p WHERE p.category.id = :categoryId";

        boolean titleNotFound = title != null && !title.isBlank();

        if(titleNotFound) {
            hql += " and lower(p.title) LIKE lower(concat('%', :title, '%'))";
        }

        Query<Product> query =  getSession()
                .createQuery(hql, Product.class)
                .setParameter("categoryId", idCategory);

        if(titleNotFound) {
            query.setParameter("title", title);
        }

        return query.getResultList();
    }

    public List<Category> findAll() {
        return getSession()
                .createQuery("from Category", Category.class)
                .getResultList();
    }

    public List<Product> findAllProducts() {
        return getSession()
                .createQuery("select p from Product p", Product.class)
                .getResultList();
    }

    public Optional<Category> findById(Long id) {
        return Optional.ofNullable(getSession().find(Category.class, id));
    }
}
