package tms.c42onl.ecommerceproject.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import tms.c42onl.ecommerceproject.dto.CommentForm;
import tms.c42onl.ecommerceproject.exception.BuyerNotFoundException;
import tms.c42onl.ecommerceproject.exception.InvalidCommentException;
import tms.c42onl.ecommerceproject.exception.ProductNotFoundException;
import tms.c42onl.ecommerceproject.service.CommentService;
import tms.c42onl.ecommerceproject.service.CurrentBuyerProvider;

import java.util.Optional;

@Controller
@RequestMapping("/products/{productId}/comments")
public class CommentController {
    private static final Logger log = LoggerFactory.getLogger(CommentController.class);
    private final CommentService service;
    private final CurrentBuyerProvider currentBuyerProvider;

    public CommentController(CommentService service, CurrentBuyerProvider currentBuyerProvider) {
        this.service = service;
        this.currentBuyerProvider = currentBuyerProvider;
    }

    @PostMapping
    public String add(@PathVariable Long productId,
                      @Valid @ModelAttribute("comment") CommentForm form,
                      BindingResult binding,
                      RedirectAttributes redirectAttributes) {
        log.trace("Comment add request: resolving current customer, productId={}", productId);
        Optional<Long> currentBuyerId = currentBuyerProvider.currentBuyerId();
        if (currentBuyerId.isEmpty()) {
            log.debug("Comment add result: REJECTED, reason=NOT_AUTHENTICATED, productId={}", productId);
            return "redirect:/login";
        }

        if (binding.hasErrors()) {
            log.debug("Comment add result: REJECTED, reason=VALIDATION, productId={}", productId);
            redirectAttributes.addFlashAttribute("commentError",
                    binding.getFieldError("text").getDefaultMessage());
            return "redirect:/products/" + productId;
        }
        try {
            service.addComment(productId, currentBuyerId.get(), form.getText());
            redirectAttributes.addFlashAttribute("commentSuccess", "Комментарий добавлен");
        } catch (ProductNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Товар не найден");
        } catch (BuyerNotFoundException e) {
            return "redirect:/login";
        } catch (InvalidCommentException e) {
            redirectAttributes.addFlashAttribute("commentError", e.getMessage());
        }
        return "redirect:/products/" + productId;
    }
}
