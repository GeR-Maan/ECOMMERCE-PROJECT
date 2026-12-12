package tms.c42onl.ecommerceproject.controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CommentForm(Long id, String authorName, String text, LocalDateTime createdAt) {}