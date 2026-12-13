package tms.c42onl.ecommerceproject.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.Exception.CategoryNotFoundException;
import tms.c42onl.ecommerceproject.dao.CategoryDAO;
import tms.c42onl.ecommerceproject.entity.Category;
import tms.c42onl.ecommerceproject.entity.Product;

import java.util.List;

@Service
@Transactional
@Slf4j
public class CategoryService {

    @Autowired
    private CategoryDAO categoryDAO;

    public List<Category> findAll() {
        log.trace("Запрос списка всех категорий");

        List<Category> categories = categoryDAO.findAll();

        log.debug("Поиск категорий завершен. Найдено категорий: {}",
                categories.size());

        return categories;
    }

    public List<Product> findProductsByCategoryIdAndTitle(
            String title, Long categoryId) {

        log.trace("Начало проверки параметров фильтрации");

        boolean hasTitle = title != null && !title.isBlank();

        List<Product> products;

        if (categoryId == null) {

            log.trace("Категория не выбрана");

            if (hasTitle) {
                log.trace("Поиск товаров по названию во всех категориях");

                products = categoryDAO.findProductsByTitle(title);
            } else {
                log.trace("Параметры фильтрации отсутствуют. Получение всех товаров");

                products = categoryDAO.findAllProducts();
            }

        } else {

            log.trace("Проверка существования выбранной категории");

            if (categoryDAO.findById(categoryId).isEmpty()) {
                log.debug("Фильтрация отклонена: категория не найдена");

                throw new CategoryNotFoundException(categoryId);
            }

            log.trace("Выбранная категория найдена");

            if (hasTitle) {
                log.trace("Объединение фильтрации по категории с поиском по названию");
            } else {
                log.trace("Применение фильтрации только по категории");
            }

            products = categoryDAO.findProductsByCategoryIdAndTitle(title, categoryId);
        }

        log.debug("Фильтрация завершена. Найдено товаров: {}", products.size());

        return products;
    }

}
