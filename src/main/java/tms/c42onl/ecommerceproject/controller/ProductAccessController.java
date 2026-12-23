package tms.c42onl.ecommerceproject.controller;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import tms.c42onl.ecommerceproject.model.UserRole;
import tms.c42onl.ecommerceproject.service.RoleAccessService;

import java.util.Optional;

@Slf4j
@Controller
@RequestMapping("/products")
public class ProductAccessController {

    private final RoleAccessService roleAccessService;


    public ProductAccessController(RoleAccessService roleAccessService) {
        this.roleAccessService = roleAccessService;
    }

    //    TODO: заменить на получение роли из обьекта User в сессии TMS-37/38
    private Optional<UserRole> getCurrentRole(HttpSession session) {
        log.trace("Extracting user role from session");
        if (session == null) {
            log.trace("Session is absent while resolving user role");
            return Optional.empty();
        }
        Object roleAttr = session.getAttribute("userRole");
        if (roleAttr instanceof UserRole role) {
            log.trace("Resolved user role={} from session", role);
            return Optional.of(role);
        }
        log.trace("No valid user role found in session");
        return Optional.empty();
    }

    @GetMapping("/new")
    public String showCreateForm(HttpSession session, HttpServletResponse response, Model model) {
        UserRole currentRole = getCurrentRole(session).orElse(null);
        log.trace("Checking publish access for endpoint=/products, role={}", currentRole);
        if (!roleAccessService.canPublishProduct(currentRole)) {
            log.debug("Blocked publish request for role={}, returning 403", currentRole);
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            return "error/403";
        }
        log.debug("Allowed publish request for role={}", currentRole);
        model.addAttribute("canPublish", true);
        model.addAttribute("isSeller", roleAccessService.isSeller(currentRole));
        model.addAttribute("isBuyer", roleAccessService.isBuyer(currentRole));

        return "product-create";
    }

    @PostMapping
    public String publishProduct(HttpSession session, HttpServletResponse response) {
        UserRole currentRole = getCurrentRole(session).orElse(null);

        if (!roleAccessService.canPublishProduct(currentRole)) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            return "error/403";
        }
        return "redirect:/products";
    }
}
