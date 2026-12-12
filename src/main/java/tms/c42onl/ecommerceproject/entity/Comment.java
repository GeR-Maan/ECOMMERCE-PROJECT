package tms.c42onl.ecommerceproject.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false, updatable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "buyer_id", nullable = false, updatable = false)
    private Buyer buyer;

    @Column(name = "comment_text",nullable = false, updatable = false)
    private String text;

    @Column(name = "created_at",nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Comment() {}
    public Comment(Product product, Buyer buyer, String text) {
        this.product = product;
        this.buyer = buyer;
        this.text = text;
        this.createdAt = LocalDateTime.now();
    }
}
