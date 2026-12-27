package tms.c42onl.ecommerceproject.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import tms.c42onl.ecommerceproject.entity.CartItem;

import java.util.List;

@Slf4j
@Aspect
@Component
public class CartLoggingAspect {

    @Pointcut("execution(* tms.c42onl.ecommerceproject.service.CartService.addCartItem(..))")
    public void addCartItemPointcut() {}

    @Before("addCartItemPointcut()")
    public void beforeAddCartItem() {
        log.trace("Начало добавления товара в корзину");
    }

    @AfterReturning("addCartItemPointcut()")
    public void afterAddCartItem() {
        log.debug("Добавление товара в корзину успешно завершено");
    }

    @AfterThrowing(
            pointcut = "addCartItemPointcut()",
            throwing = "exception"
    )
    public void afterAddCartItemException(Exception exception) {
        log.error("Ошибка при добавлении товара в корзину", exception);
    }

    @Pointcut("execution(* tms.c42onl.ecommerceproject.service.CartService.deleteCartItem(..))")
    public void deleteCartItemPointcut() {}

    @Before("deleteCartItemPointcut()")
    public void beforeDeleteCartItem() {
        log.trace("Начало удаления товара из корзины");
    }

    @AfterReturning("deleteCartItemPointcut()")
    public void afterDeleteCartItem() {
        log.debug("Удаление товара из корзины успешно завершено");
    }

    @AfterThrowing(
            pointcut = "deleteCartItemPointcut()",
            throwing = "exception"
    )
    public void afterDeleteCartItemException(Exception exception) {
        log.error("Ошибка при удалении товара из корзины", exception);
    }

    @Pointcut("execution(* tms.c42onl.ecommerceproject.service.CartService.findAll(..))")
    public void findAllPointcut() {}

    @Before("findAllPointcut()")
    public void beforeFindAll() {
        log.trace("Начало поиска всех товаров в корзине");
    }

    @AfterReturning(
            pointcut = "findAllPointcut()",
            returning = "items"
    )
    public void afterFindAll(List<CartItem> items) {
        log.debug("Поиск товаров в корзине завершён. Найдено позиций: {}",
                items.size());
    }

    @AfterThrowing(
            pointcut = "findAllPointcut()",
            throwing = "exception"
    )
    public void afterFindAllException(Exception exception) {
        log.error("Ошибка при получении товаров из корзины", exception);
    }
}