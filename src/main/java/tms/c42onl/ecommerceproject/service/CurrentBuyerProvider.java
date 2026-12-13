package tms.c42onl.ecommerceproject.service;

import java.util.Optional;

public interface CurrentBuyerProvider {
    Optional<Long> currentBuyerId();
}
