package tms.c42onl.ecommerceproject.dto;

import java.time.LocalDateTime;

public record CommentView(Long id, String authorName, String text, LocalDateTime createdAt) {}