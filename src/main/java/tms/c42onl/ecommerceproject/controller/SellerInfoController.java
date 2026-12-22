package tms.c42onl.ecommerceproject.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import tms.c42onl.ecommerceproject.dto.SellerInfoDto;
import tms.c42onl.ecommerceproject.exception.SellerAccessDeniedException;
import tms.c42onl.ecommerceproject.service.SellerInfoService;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/profile/seller-info")
public class SellerInfoController {

    private final SellerInfoService sellerInfoService;

    @GetMapping
    public String showSellerInfo(Model model) {

        log.trace("Seller info: preparing form");

        model.addAttribute(
                "sellerInfoDto",
                sellerInfoService.getSellerInfo()
        );

        return "seller-info-preview";
    }

    @PostMapping
    public String saveSellerInfo(
            @Valid @ModelAttribute("sellerInfoDto")
            SellerInfoDto dto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        log.trace("Seller info: checking access");

        sellerInfoService.getSellerInfo();

        log.trace("Seller info: checking validation result");

        if (bindingResult.hasErrors()) {

            log.debug(
                    "Seller info form rejected: errors={}",
                    bindingResult.getErrorCount()
            );

            return "seller-info-preview";
        }

        sellerInfoService.saveSellerInfo(dto);

        log.debug("Seller info: save completed");

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Сведения продавца успешно сохранены"
        );

        return "redirect:/profile/seller-info";
    }

    @ExceptionHandler(SellerAccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ResponseBody
    public String handleAccessDenied() {

        return "Доступ разрешён только продавцам";
    }
}