package tms.c42onl.ecommerceproject.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CommentForm(
        @NotBlank(message = "Комментарий не может быть пустым")
        @Size(max = 2000, message = "Не более 2000 символов")
        String text
) {}