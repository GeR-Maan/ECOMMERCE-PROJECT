package tms.c42onl.ecommerceproject.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import tms.c42onl.ecommerceproject.entity.SellerInfo;

import java.util.Optional;

@Repository
public class SellerInfoDao {

    @PersistenceContext
    private EntityManager entityManager;

    public Optional<SellerInfo> findById(Long id) {
        return Optional.ofNullable(
                entityManager.find(SellerInfo.class, id)
        );
    }

    public void save(SellerInfo sellerInfo) {
        entityManager.persist(sellerInfo);
    }

    public SellerInfo update(SellerInfo sellerInfo) {
        return entityManager.merge(sellerInfo);
    }
}
