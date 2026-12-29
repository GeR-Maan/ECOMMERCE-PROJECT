package tms.c42onl.ecommerceproject.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import tms.c42onl.ecommerceproject.dto.UserProfileDto;
import tms.c42onl.ecommerceproject.entity.User;
import tms.c42onl.ecommerceproject.service.ProfileService;

import java.security.Principal;
import java.util.Optional;

@Controller
public class ProfileController {

    private static final Logger log = LoggerFactory.getLogger(ProfileController.class);

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/profile")
    public String profilePage(HttpServletRequest request, HttpSession session, Model model) {
        log.trace("GET /profile: request received");

        String email = resolveCurrentUserEmail(request, session);

        if (email == null || email.isBlank()) {
            log.trace("GET /profile: current user is guest or not authenticated");
            return "redirect:/login";
        }

        log.trace("GET /profile: current user resolved, loading model");

        Optional<UserProfileDto> profileOpt = profileService.getCurrentUserProfile(email);

        if (profileOpt.isEmpty()) {
            log.trace("GET /profile: model loading failed, user not found");
            return "redirect:/login?error";
        }

        UserProfileDto user = profileOpt.get();

        model.addAttribute("user", user);

        if (user.isSeller()) {
            log.trace("GET /profile: seller section enabled");
            SellerInfoDto sellerInfoDto = profileService.getSellerInfoForModel();
            model.addAttribute("sellerInfoDto", sellerInfoDto);
        }

        log.trace("GET /profile: view model prepared");
        log.debug("Profile page load result: status=SUCCESS, role={}", user.getRole());

        return "profile";
    }

    private String resolveCurrentUserEmail(HttpServletRequest request, HttpSession session) {
        Principal principal = request.getUserPrincipal();
        if (principal != null && principal.getName() != null && !principal.getName().isBlank()) {
            log.trace("Current user resolved from Principal");
            return principal.getName();
        }

        if (session == null) {
            return null;
        }

        String[] userAttrs = {"currentUser", "loggedUser", "user", "authenticatedUser"};
        for (String attr : userAttrs) {
            Object value = session.getAttribute(attr);
            if (value instanceof User u && u.getEmail() != null && !u.getEmail().isBlank()) {
                log.trace("Current user resolved from session attribute");
                return u.getEmail();
            }
        }

        String[] emailAttrs = {"email", "currentUserEmail", "userEmail"};
        for (String attr : emailAttrs) {
            Object value = session.getAttribute(attr);
            if (value instanceof String s && !s.isBlank()) {
                log.trace("Current user email resolved from session attribute");
                return s;
            }
        }

        return null;
    }
}