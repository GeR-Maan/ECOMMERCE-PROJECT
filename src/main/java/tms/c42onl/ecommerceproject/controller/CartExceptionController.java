package tms.c42onl.ecommerceproject.controller;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import tms.c42onl.ecommerceproject.Exception.CartNotFoundException;

@ControllerAdvice(annotations = {ControllerAdvice.class})
public class CartExceptionController {

    @ExceptionHandler(CartNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleCartNotFoundException(CartNotFoundException e,
                                              Model model){
        model.addAttribute("message", e.getMessage());
        return "error";
    }
}
