package tms.c42onl.ecommerceproject.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.entity.User;

import java.util.Optional;

@Repository
@Transactional
public class AccountDAO {

    @Autowired
    SessionFactory sessionFactory;

    public Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    public void deleteAccount(User user) {
        getSession().remove(user);
    }

    public Optional<User> findAccountByEmail(String email) {
        return Optional.ofNullable(getSession()
                .createQuery("from User where email =:email", User.class)
                .setParameter("email", email)
                .uniqueResult());
    }
}
