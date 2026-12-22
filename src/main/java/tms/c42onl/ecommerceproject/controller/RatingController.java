    package tms.c42onl.ecommerceproject.controller;

    import jakarta.validation.Valid;
    import org.springframework.stereotype.Controller;
    import org.springframework.validation.BindingResult;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.web.servlet.mvc.support.RedirectAttributes;
    import tms.c42onl.ecommerceproject.dto.RatingDto;
    import tms.c42onl.ecommerceproject.service.CurrentUserProvider;
    import tms.c42onl.ecommerceproject.service.RatingService;

    @Controller
    @RequestMapping("/products")
    public class RatingController {

        private final RatingService ratingService;
        private final CurrentUserProvider currentUserProvider;

        public RatingController(RatingService ratingService,
                                CurrentUserProvider currentUserProvider) {
            this.ratingService = ratingService;
            this.currentUserProvider = currentUserProvider;
        }

        @PostMapping("/{id}/ratings")
        public String saveRating(
                @PathVariable("id") Long productId,
                @Valid @ModelAttribute("ratingDto") RatingDto ratingDto,
                BindingResult bindingResult,
                RedirectAttributes redirectAttributes) {

            if (bindingResult.hasErrors()) {
                redirectAttributes.addFlashAttribute(
                        "ratingError", "Оценка должна быть от 1 до 5");

                return "redirect:/products/" + productId;
            }

            Long userId = currentUserProvider.getCurrentUserId();

            if (userId == null) {
                redirectAttributes.addFlashAttribute(
                        "ratingError", "Необходимо авторизоваться");

                return "redirect:/products/" + productId;
            }

            try {
                ratingService.saveRating(
                        userId, productId, ratingDto.getValue());

                redirectAttributes.addFlashAttribute(
                        "ratingSuccess", "Оценка успешно сохранена");

            } catch (IllegalArgumentException e) {
                redirectAttributes.addFlashAttribute(
                        "ratingError", e.getMessage());
            }

            return "redirect:/products/" + productId;
        }
    }