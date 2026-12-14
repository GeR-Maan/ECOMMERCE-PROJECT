package tms.c42onl.ecommerceproject.service;

import java.util.Optional;

public interface CurrentSellerProvider {

    Optional<Long> currentSellerId();
}