package tms.c42onl.ecommerceproject.entity;


import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import tms.c42onl.ecommerceproject.model.UserRole;

public class User {

    @Enumerated(EnumType.STRING)
    private UserRole role;
}
