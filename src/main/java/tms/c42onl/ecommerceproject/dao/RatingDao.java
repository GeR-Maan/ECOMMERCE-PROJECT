package tms.c42onl.ecommerceproject.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import tms.c42onl.ecommerceproject.entity.Rating;

import java.util.Optional;

@Repository
public class RatingDao {

    @PersistenceContext
    private EntityManager entityManager;

    public Optional<Rating> findByUserIdAndProductId(
            Long userId, Long productId) {

        return entityManager.createQuery(
                        """
                        SELECT r FROM Rating r
                        WHERE r.user.id = :userId
                        AND r.product.id = :productId
                        """, Rating.class)
                .setParameter("userId", userId)
                .setParameter("productId", productId)
                .getResultList()
                .stream()
                .findFirst();
    }

    public void save(Rating rating) {
        entityManager.persist(rating);
    }

    public Rating update(Rating rating) {
        return entityManager.merge(rating);
    }
}