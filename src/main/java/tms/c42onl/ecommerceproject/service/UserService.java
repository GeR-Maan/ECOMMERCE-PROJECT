package tms.c42onl.ecommerceproject.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.dao.UserDao;
import tms.c42onl.ecommerceproject.entity.User;

import java.util.Optional;

@Service
@Slf4j
public class UserService {
    @Autowired
    private UserDao userDao;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public boolean registerAccount(User user) {
        log.trace("Регистрация: старт проверки уникальности email");
        User existing = userDao.findByEmail(user.getEmail());
        log.trace("Регистрация: проверка уникальности завершена, duplicate={}", existing != null);

        if (existing != null) {
            log.debug("Регистрация завершена: status={}", "DUPLICATE_EMAIL");
            return false;
        }

        log.trace("Регистрация: старт хеширования пароля");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        log.trace("Регистрация: хеширование пароля завершено");

        log.trace("Регистрация: старт сохранения пользователя");
        userDao.save(user);
        log.trace("Регистрация: сохранение пользователя завершено");

        log.debug("Регистрация завершена: status={}", "OK");
        return true;
    }

    public Optional<User> login(String email, String password) {
        log.trace("Вход: старт проверки аутентификации");
        User user = userDao.findByEmail(email);
        if (user == null) {
            log.trace("Вход: пользователь не найден");
            log.debug("Вход отклонён: status={}", "LOGIN_FAILED");
            return Optional.empty();
        }
        log.trace("Вход: пользователь найден, проверка пароля");
        if (passwordEncoder.matches(password, user.getPassword())) {
            log.trace("Вход: пароль подтверждён");
            log.debug("Вход выполнен: status={}", "LOGIN_SUCCESS");
            return Optional.of(user);
        }
        log.trace("Вход: пароль не совпал");
        log.debug("Вход отклонён: status={}", "LOGIN_FAILED");
        return Optional.empty();
    }
}
