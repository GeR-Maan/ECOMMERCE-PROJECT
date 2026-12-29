package tms.c42onl.ecommerceproject.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tms.c42onl.ecommerceproject.entity.User;
import tms.c42onl.ecommerceproject.service.UserService;

import java.util.Optional;

@Slf4j
@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String viewLogin() {
        log.trace("GET /login: старт подготовки формы входа");
        log.trace("GET /login: форма входа подготовлена");
        return "login";
    }

    @PostMapping("/login")
    public String authenticateUser(
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "password", required = false) String password,
            Model model,
            HttpSession session) {

        log.trace("POST /login: старт обработки входа");

        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            log.trace("POST /login: пустые email или пароль");
            model.addAttribute("error", "Неверный email или пароль");
            log.debug("Вход отклонён: status={}", "LOGIN_FAILED");
            return "login";
        }

        log.trace("POST /login: вызов сервиса проверки учётных данных");
        Optional<User> user = userService.login(email, password);
        log.trace("POST /login: результат проверки получен, success={}", user.isPresent());

        if (user.isEmpty()) {
            model.addAttribute("error", "Неверный email или пароль");
            log.debug("Вход отклонён: status={}", "LOGIN_FAILED");
            return "login";
        }

        log.trace("POST /login: запись авторизованного состояния в сессию");
        session.setAttribute("userId", user.get().getId());
        session.setAttribute("userRole", user.get().getRole()); //TODO: согласовать роль

        log.debug("Вход выполнен: status={}", "LOGIN_SUCCESS");
        log.trace("POST /login: подготовка редиректа после успешного входа");
        return "redirect:/";  //TODO: поменять на нужную страницу!
    }

    @PostMapping("/logout")
    public String logoutUser(HttpServletRequest request) {
        log.trace("Выход: старт завершения авторизованной сессии");

        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("userId") != null) {
            log.trace("Выход: активная сессия найдена, завершение сессии");
            session.invalidate();
            log.trace("Выход: сессия завершена");
        } else {
            log.trace("Выход: активная сессия отсутствует");
        }

        log.debug("Выход выполнен: status={}", "LOGOUT");
        log.trace("Выход: подготовка редиректа на /login");
        return "redirect:/login";
    }
}