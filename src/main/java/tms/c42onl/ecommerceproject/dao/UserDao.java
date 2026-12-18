package tms.c42onl.ecommerceproject.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.entity.User;
import java.util.List;

//DAO для работы с сущностью User через Hibernate.
@Repository
@Transactional
public class UserDao {
    @Autowired
    private SessionFactory sessionFactory;

    public void save(User user) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(user);
    }

    public void update(User user) {
        Session session = sessionFactory.getCurrentSession();
        session.merge(user);
    }

    public void delete(User user) {
        Session session = sessionFactory.getCurrentSession();
        session.remove(user);
    }

    public User findById(long id) {
        Session session = sessionFactory.getCurrentSession();
        return session.find(User.class, id);
    }

    public User findByEmail(String email) {
        Session session = sessionFactory.getCurrentSession();
        List<User> users = session.createQuery("from User where email = :email", User.class)
                .setParameter("email", email)
                .getResultList();
        return users.isEmpty() ? null : users.getFirst();
    }
}
