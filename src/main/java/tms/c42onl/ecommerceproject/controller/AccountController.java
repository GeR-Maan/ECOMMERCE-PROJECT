package tms.c42onl.ecommerceproject.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import tms.c42onl.ecommerceproject.entity.User;
import tms.c42onl.ecommerceproject.service.AccountService;

@Slf4j
@Controller
@RequestMapping("/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private SecurityContextLogoutHandler securityContextLogoutHandler;

    @GetMapping
    public String showAccountProfile(Authentication authentication, Model model) {
        model.addAttribute("username", authentication.getName());
        return "account";
    }

    @PostMapping("/delete")
    public String deleteAccount(Authentication authentication,
                                HttpServletRequest request,
                                HttpServletResponse response) {

        User user = (User) authentication.getPrincipal();

        accountService.deleteAccount(user);

        securityContextLogoutHandler.logout(request, response, authentication);
        log.trace("Сессия пользователя завершена после удаления аккаунта");

        return "redirect:/login";
    }
}