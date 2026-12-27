package tms.c42onl.ecommerceproject.dao;

import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import tms.c42onl.ecommerceproject.entity.Cart;
import tms.c42onl.ecommerceproject.entity.CartItem;
import tms.c42onl.ecommerceproject.entity.Product;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class CartDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    public Optional<Cart> findById(Long id) {
        return getSession()
                .createQuery("select c from Cart c where id = :id", Cart.class)
                .setParameter("id", id)
                .uniqueResultOptional();
    }

    public Optional<Product> findProductById(Long id) {
        return Optional.ofNullable(getSession().find(Product.class, id));
    }

    public List<CartItem> findAll(Long cartId) {
        return getSession()
                .createQuery("select c from CartItem c join fetch c.product where c.cart.id = :cartId order by c.id",
                        CartItem.class)
                .setParameter("cartId", cartId)
                .getResultList();
    }

    public Optional<CartItem> findItemById(Long id, Long cartId) {
        return getSession()
                .createQuery("select c from CartItem c where id = :id and c.cart.id = :cartId", CartItem.class)
                .setParameter("id", id)
                .setParameter("cartId", cartId)
                .uniqueResultOptional();
    }

    public Optional<CartItem> findItemByProduct(Long cartId, Long productId) {
        return getSession()
                .createQuery("select c from CartItem c where c.cart.id = :cartId and c.product.id = :productId", CartItem.class)
                .setParameter("cartId", cartId)
                .setParameter("productId", productId)
                .uniqueResultOptional();
    }

    public void saveCart(CartItem item) {
        getSession().persist(item);
    }

    public void removeCart(CartItem item) {
        getSession().remove(item);
    }
}
