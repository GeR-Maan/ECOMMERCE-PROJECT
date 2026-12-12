CREATE TABLE comments (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES products(id),
    buyer_id BIGINT NOT NULL REFERENCES buyers(id),
    comment_text VARCHAR(1000) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_comments_text_not_blank CHECK (length(btrim(comment_text)) > 0)
    );
CREATE INDEX comments_product_id_idx ON comments(product_id, created_at DESC);