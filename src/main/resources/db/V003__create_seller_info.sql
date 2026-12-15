CREATE TABLE seller_info (
                             id BIGSERIAL PRIMARY KEY,
                             user_id BIGINT NOT NULL UNIQUE,

                             business_type VARCHAR(50) NOT NULL,
                             business_name VARCHAR(255) NOT NULL,
                             registration_number VARCHAR(50) NOT NULL,
                             phone VARCHAR(30) NOT NULL,
                             email VARCHAR(255) NOT NULL,

                             CONSTRAINT fk_seller_info_user
                                 FOREIGN KEY (user_id)
                                     REFERENCES users(id),

                             CONSTRAINT chk_seller_info_business_type
                                 CHECK (business_type IN (
                                                          'INDIVIDUAL_ENTREPRENEUR',
                                                          'LEGAL_ENTITY'
                                     ))
);