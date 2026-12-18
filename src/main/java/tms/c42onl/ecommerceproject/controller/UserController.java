package tms.c42onl.ecommerceproject.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import tms.c42onl.ecommerceproject.entity.User;
import tms.c42onl.ecommerceproject.service.UserService;

@Slf4j
@Controller
@RequestMapping("/registration")
public class UserController {

    @Autowired
    UserService userService;

    //Показывает пустую форму регистрации.
    @GetMapping
    public String viewAccount(Model model) {
        log.trace("GET /registration: старт подготовки формы регистрации");
        model.addAttribute("user", new User());
        log.trace("GET /registration: форма регистрации подготовлена");
        return "registration";
    }

    //Обрабатывает отправку формы
    @PostMapping
    public String registerAccount(@Valid @ModelAttribute("user") User user,
                                  BindingResult bindingResult,
                                  Model model) {
        log.trace("POST /registration: старт обработки запроса");

        if (bindingResult.hasErrors()) {
            log.trace("POST /registration: валидация не пройдена, ошибок={}", bindingResult.getErrorCount());
            log.debug("Регистрация отклонена: status={}", "VALIDATION_FAILED");
            return "registration";
        }

        log.trace("POST /registration: валидация пройдена");

        if (userService.registerAccount(user)) {
            log.debug("Регистрация завершена: status={}", "SUCCESS");
            log.trace("POST /registration: подготовка редиректа на /login");
            return "redirect:/registration";
        } else {
            log.debug("Регистрация отклонена: status={}", "DUPLICATE_EMAIL");
            model.addAttribute("error", "Данный email уже существует");
            log.trace("POST /registration: возврат формы с сообщением об ошибке");
            return "registration";
        }
    }
}
