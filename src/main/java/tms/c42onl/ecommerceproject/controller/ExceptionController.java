package tms.c42onl.ecommerceproject.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import tms.c42onl.ecommerceproject.Exception.CategoryNotFoundException;

@ControllerAdvice
public class ExceptionController {

    @ExceptionHandler(RuntimeException.class)
        public String handler(RuntimeException e, Model model) {
        model.addAttribute("message", e.getMessage());
        return "error";
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public String handleCategoryNotFoundException(CategoryNotFoundException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "error";
    }
}
