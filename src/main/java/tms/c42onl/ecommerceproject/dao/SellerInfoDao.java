package tms.c42onl.ecommerceproject.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import tms.c42onl.ecommerceproject.entity.SellerInfo;
import tms.c42onl.ecommerceproject.entity.User;

import java.util.Optional;

@Repository
public class SellerInfoDao {

    @PersistenceContext
    private EntityManager entityManager;

    public Optional<SellerInfo> findByUserId(Long userId) {
        return entityManager.createQuery(
                        "SELECT s FROM SellerInfo s WHERE s.user.id = :userId",
                        SellerInfo.class
                )
                .setParameter("userId", userId)
                .getResultList()
                .stream()
                .findFirst();
    }

    public Optional<User> findUserById(Long userId) {
        return Optional.ofNullable(
                entityManager.find(User.class, userId)
        );
    }

    public void save(SellerInfo sellerInfo) {
        entityManager.persist(sellerInfo);
    }

    public SellerInfo update(SellerInfo sellerInfo) {
        return entityManager.merge(sellerInfo);
    }
}
