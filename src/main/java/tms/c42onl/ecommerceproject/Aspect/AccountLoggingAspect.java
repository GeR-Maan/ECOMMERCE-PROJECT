package tms.c42onl.ecommerceproject.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class AccountLoggingAspect {

    @Pointcut("execution(* tms.c42onl.ecommerceproject.service.AccountService.deleteAccount(..))")
    public void deleteAccountPointcut() {
    }

    @Before("deleteAccountPointcut()")
    public void beforeDeletedAccount() {
        log.trace("Начало удаления аккаунта пользователя");
    }

    @AfterReturning("deleteAccountPointcut()")
    public void afterDeletedAccount() {
        log.debug("Метод удаления аккаунта успешно завершён");
    }

    @AfterThrowing(
            pointcut = "deleteAccountPointcut()",
            throwing = "exception"

    )
    public void afterDeletedAccountException(Exception exception){
        log.error("Ошибка при удалении аккаунта пользователя", exception);
    }

    @Pointcut("execution(* tms.c42onl.ecommerceproject.service.AccountService.loadUserByUsername(..))")
    public void loadAccountPointcut() {
    }

    @Before("loadAccountPointcut()")
    public void beforeLoadAccount() {
        log.trace("Загрузка пользователя: поиск учётной записи");
    }

    @AfterReturning("loadAccountPointcut()")
    public void afterLoadAccount() {
        log.trace("Пользователь успешно найден");
    }

    @AfterThrowing(
            pointcut = "loadAccountPointcut()",
            throwing = "exception"

    )
    public void afterLoadAccountException(Exception exception){
        log.error("Ошибка при поиске аккаунта пользователя", exception);
    }

}
