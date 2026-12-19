package tms.c42onl.ecommerceproject.service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.dao.ProductSearchDao;
import tms.c42onl.ecommerceproject.entity.Product;

// TODO: +
@Service
public class ProductSearchServiceImpl implements ProductSearchService {
    private static final Logger log = LoggerFactory.getLogger(ProductSearchServiceImpl.class);
    private final ProductSearchDao productSearchDao;

    @Autowired
    public ProductSearchServiceImpl(ProductSearchDao productSearchDao) {
        this.productSearchDao = productSearchDao;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> searchProducts(String rawSearchQuery, Long categoryId) {
        log.trace("Service: начало проверки входящих параметров поиска");

        String normalizedTitle = null;
        boolean hasSearchCondition = false;

        // ТЗ: Явная обработка пустого запроса (isBlank ловит пробелы)
        if (rawSearchQuery != null && !rawSearchQuery.isBlank()) {
            normalizedTitle = rawSearchQuery.trim();
            hasSearchCondition = true;
            log.trace("Service: поисковая строка прошла проверку и нормализована");
        } else {
            log.trace("Service: поисковая строка пуста — условие поиска не применяется");
        }

        List<Product> results = productSearchDao.searchByTitleAndCategory(normalizedTitle, categoryId);

        // ТЗ: DEBUG фиксирует наличие условия и количество результатов БЕЗ текста запроса
        log.debug("Поиск завершён. Наличие условия: {}, найдено результатов: {}", hasSearchCondition, results.size());

        return results;
    }
}
