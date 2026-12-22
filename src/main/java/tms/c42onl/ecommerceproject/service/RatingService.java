package tms.c42onl.ecommerceproject.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.dao.RatingDao;
import tms.c42onl.ecommerceproject.entity.Product;
import tms.c42onl.ecommerceproject.entity.Rating;
import tms.c42onl.ecommerceproject.entity.User;

import java.util.Optional;

@Slf4j
@Service
public class RatingService {

    private final RatingDao ratingDao;

    @PersistenceContext
    private EntityManager entityManager;

    public RatingService(RatingDao ratingDao) {
        this.ratingDao = ratingDao;
    }

    @Transactional
    public void saveRating(Long userId, Long productId,
                           Integer value) {

        log.trace("Проверка диапазона оценки");

        if (value == null || value < 1 || value > 5) {
            log.debug("Оценка отклонена: неверный диапазон");
            throw new IllegalArgumentException(
                    "Оценка должна быть от 1 до 5");
        }

        log.trace("Проверка существования товара");

        Product product = entityManager.find(
                Product.class, productId);

        if (product == null) {
            log.debug("Оценка отклонена: товар не найден");
            throw new IllegalArgumentException(
                    "Товар не найден");
        }

        log.trace("Проверка существования пользователя");

        User user = entityManager.find(User.class, userId);

        if (user == null) {
            log.debug("Оценка отклонена: пользователь не найден");
            throw new IllegalArgumentException(
                    "Пользователь не найден");
        }

        log.trace("Проверка наличия предыдущей оценки");

        Optional<Rating> existingRating =
                ratingDao.findByUserIdAndProductId(
                        userId, productId);

        if (existingRating.isPresent()) {

            Rating rating = existingRating.get();
            rating.setValue(value);

            log.trace("Обновление существующей оценки");

            ratingDao.update(rating);
            entityManager.flush();

            log.debug("Результат сохранения: оценка обновлена");

        } else {

            Rating rating = new Rating();
            rating.setUser(user);
            rating.setProduct(product);
            rating.setValue(value);

            log.trace("Создание новой оценки");

            ratingDao.save(rating);
            entityManager.flush();

            log.debug("Результат сохранения: оценка создана");
        }
    }

    @Transactional(readOnly = true)
    public Optional<Integer> getUserRating(
            Long userId, Long productId) {

        return ratingDao
                .findByUserIdAndProductId(userId, productId)
                .map(Rating::getValue);
    }
}