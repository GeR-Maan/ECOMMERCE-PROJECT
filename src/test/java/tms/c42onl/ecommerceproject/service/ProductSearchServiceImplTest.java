package tms.c42onl.ecommerceproject.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tms.c42onl.ecommerceproject.dao.ProductSearchDao;
import tms.c42onl.ecommerceproject.entity.Product;

import java.util.Collections;
import java.util.List;



import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;
// TODO: +
@ExtendWith(MockitoExtension.class)
public class ProductSearchServiceImplTest {

    @Mock
    private ProductSearchDao productSearchDao; // Имитация DAO

    @InjectMocks
    private ProductSearchServiceImpl searchService; // тестируемый сервис
    // 1 поиск с пробелами (успех)
    @Test
    @DisplayName("Поиск успешный: пробелы обрезаются, отображение товар")
    void searchProducts_WithSpaces_TrimsQuery() {
        Product mockProduct = new Product();
        mockProduct.setTitle("iPhone 15");

        //  мок
        when(productSearchDao.searchByTitleAndCategory("iPhone", null))
                .thenReturn(List.of(mockProduct));

        // вызов реального метода
        List<Product> result = searchService.searchProducts("  iPhone  ", null);

        // проверка - DAO получил уже очищенную строку
        assertEquals(1, result.size());
        verify(productSearchDao, times(1)).searchByTitleAndCategory("iPhone", null);
    }

    // 2 поиск без категории (по всему каталогу)
    @Test
    @DisplayName("Поиск без указания категории (поиск по всему каталогу)")
    void searchProducts_WithoutCategory_ReturnsAllMatching() {
        Product phone = new Product();
        phone.setTitle("iPhone 15");

        when(productSearchDao.searchByTitleAndCategory("iPhone", null))
                .thenReturn(List.of(phone));

        List<Product> result = searchService.searchProducts("iPhone", null);

        assertEquals(1, result.size());
        verify(productSearchDao, times(1)).searchByTitleAndCategory("iPhone", null);
    }

    // 3 один товар
    @Test
    @DisplayName("Один товар (отображение одного результата поиска) ")
    void searchProducts_OneProduct_ReturnsOne() {
        Product phone = new Product();
        phone.setTitle("Galaxy S24");

        when(productSearchDao.searchByTitleAndCategory("Samsung", null))
                .thenReturn(List.of(phone));

        List<Product> result = searchService.searchProducts("Samsung", null);

        assertEquals(1, result.size());
        verify(productSearchDao, times(1)).searchByTitleAndCategory("Samsung", null);
    }
    // 4 два товара
    @Test
    @DisplayName("Два товара (отображение списка из двух элементов)")
    void searchProducts_TwoProducts_ReturnsTwo() {
        Product phone1 = new Product();
        phone1.setTitle("iPhone 15");

        Product phone2 = new Product();
        phone2.setTitle("iPhone 14");

        when(productSearchDao.searchByTitleAndCategory("iPhone", null))
                .thenReturn(List.of(phone1, phone2));

        List<Product> result = searchService.searchProducts("iPhone", null);

        assertEquals(2, result.size());
        verify(productSearchDao, times(1)).searchByTitleAndCategory("iPhone", null);


    }

    // 5 категория без товаров (пустой список)

    @Test
    @DisplayName("Категория без товаров: возвращается пустой список")
    void searchProducts_CategoryWithoutProducts_ReturnsEmpty() {



        when(productSearchDao.searchByTitleAndCategory("iPhone", 99L))
                .thenReturn(Collections.emptyList());

        List<Product> result = searchService.searchProducts("iPhone", 99L);

        assertTrue(result.isEmpty());
        verify(productSearchDao, times(1)).searchByTitleAndCategory("iPhone", 99L);
    }

    // 6 пустой запрос (пробелы)
    @Test
    @DisplayName("Пустой запрос (в DAO передаётся null)")
    void searchProducts_EmptyQuery_PassesNullToDao() {
        when(productSearchDao.searchByTitleAndCategory(null, null))
                .thenReturn(Collections.emptyList());

        List<Product> result = searchService.searchProducts("     ", null);

        assertTrue(result.isEmpty());
        verify(productSearchDao, times(1)).searchByTitleAndCategory(null, null);
    }

    // 7 поиск категория выбрана (товар есть)
    @Test
    @DisplayName("Поиск с категорией: передаются title и categoryId")
    void searchProducts_WithCategory_PassesBoth() {
        Product phone = new Product();
        phone.setTitle("iPhone 15");

        when(productSearchDao.searchByTitleAndCategory("iPhone", 1L))
                .thenReturn(List.of(phone));

        List<Product> result = searchService.searchProducts("iPhone", 1L);

        assertEquals(1, result.size());
        verify(productSearchDao, times(1)).searchByTitleAndCategory("iPhone", 1L);
    }

    // 8 Нет совпадений (отрицательный сценарий)
    @Test
    @DisplayName("Совпадения не найдены - возврат пустого списка")
    void searchProducts_NoMatches_ReturnsEmpty() {
        when(productSearchDao.searchByTitleAndCategory("Космолет", null))
                .thenReturn(Collections.emptyList());

        List<Product> result = searchService.searchProducts("Космолет", null);

        assertTrue(result.isEmpty());
        verify(productSearchDao, times(1)).searchByTitleAndCategory("Космолет", null);
    }
    // 9 категория есть, товаров нет (title = null, categoryId = 1)
    @Test
    @DisplayName("Категория выбрана, имя товара не введено ")
    void searchProducts_OnlyCategory_PassesNullTitle() {
        when(productSearchDao.searchByTitleAndCategory(null, 1L))
                .thenReturn(List.of(new Product()));

        List<Product> result = searchService.searchProducts(null, 1L);

        assertEquals(1, result.size());
        verify(productSearchDao, times(1)).searchByTitleAndCategory(null, 1L);
    }

}
