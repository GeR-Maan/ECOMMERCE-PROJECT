package tms.c42onl.ecommerceproject.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import tms.c42onl.ecommerceproject.exception.ProductNotFoundException;
import tms.c42onl.ecommerceproject.service.CommentService;

@Controller
@RequestMapping("/products/{productId}/comments")
public class CommentController {
    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    public String add(@PathVariable Long productId,
                      @Valid @ModelAttribute("comment") CommentForm form,
                      BindingResult binding,
                      RedirectAttributes redirectAttributes){
        if(binding.hasErrors()){
            redirectAttributes.addFlashAttribute("commentError" ,
                    binding.getFieldError("text").getDefaultMessage());
            return "redirect:/products/" + productId;
        }
        try {
            service.addComment(productId, form.text());
        }
        catch (ProductNotFoundException e){
            redirectAttributes.addFlashAttribute("commentError", "Товар не найден");
        }
        return "redirect:/products/";
    }
}
