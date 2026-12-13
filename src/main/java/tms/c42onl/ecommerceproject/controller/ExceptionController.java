package tms.c42onl.ecommerceproject.controller;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import tms.c42onl.ecommerceproject.Exception.CategoryNotFoundException;

@ControllerAdvice(annotations = {ControllerAdvice.class})
public class ExceptionController {

    @ExceptionHandler(RuntimeException.class)
        public String handler(RuntimeException e, Model model) {
        model.addAttribute("message", e.getMessage());
        return "error";
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleCategoryNotFoundException(
            CategoryNotFoundException ex,
            Model model) {

        model.addAttribute("message",
                "Выбранная категория не найдена.");

        return "error";
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleMethodArgumentTypeMismatchException(Model model) {
        model.addAttribute("message", "Переданы некорректные параметры фильтрации.");
        return "error";
    }
}
