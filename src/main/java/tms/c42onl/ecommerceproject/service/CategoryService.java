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
        log.trace("Поиск всех категорий");
        List<Category> all = categoryDAO.findAll();
        log.debug("Поиск всех категорий завершен. Найдено категорий :{}", all.size());
        return all;
    }

    public List<Product> findProductsByCategoryIdAndTitle(String title, Long categoryId) {
        log.trace("Проверка существования категории в базе данных");
        if(categoryDAO.findById(categoryId).isEmpty()) {
            log.debug("Фильтрация отклонена: категория не найдена");
            throw new CategoryNotFoundException(categoryId);
        }

        List<Product> products;

        log.trace("Категория найдена. Проверка поисковой строки");
        if(title == null || title.isBlank()) {
            log.trace("Применение фильтрации только по категории");
            products = categoryDAO.findProductsByCategoryId(categoryId);
        } else  {
            log.trace("Объединение фильтрации по категории с поиском по названию");
            products =  categoryDAO.findProductsByCategoryIdAndTitle(title, categoryId);
        }

        log.debug("Фильтрация завершена. Найдено товаров :{}", products.size());
        return products;
    }

}
