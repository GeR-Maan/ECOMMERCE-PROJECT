package tms.c42onl.ecommerceproject.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import tms.c42onl.ecommerceproject.entity.Cart;

import java.util.List;

@Repository
public class CartDAO {

    @Autowired
    SessionFactory sessionFactory;

    public Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    public List<Cart> findAll() {
        return getSession()
                .createQuery("select c from Cart c ", Cart.class)
                .getResultList();

    }

    public void saveCart() {

    }

    public void removeCart() {

    }
}
