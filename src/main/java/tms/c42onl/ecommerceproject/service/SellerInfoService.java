package tms.c42onl.ecommerceproject.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.dao.SellerInfoDao;
import tms.c42onl.ecommerceproject.dto.SellerInfoDto;
import tms.c42onl.ecommerceproject.entity.SellerInfo;
import tms.c42onl.ecommerceproject.entity.User;
import tms.c42onl.ecommerceproject.entity.enums.UserRole;
import tms.c42onl.ecommerceproject.exception.SellerAccessDeniedException;
import jakarta.validation.Validator;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.Set;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class SellerInfoService {

    private final SellerInfoDao sellerInfoDao;
    private final CurrentSellerProvider currentSellerProvider;
    private final Validator validator;

    @Transactional(readOnly = true)
    public SellerInfoDto getSellerInfo() {

        User user = requireSeller();

        log.trace("Seller info: loading from database");

        Optional<SellerInfo> sellerInfo =
                sellerInfoDao.findByUserId(user.getId());

        log.debug("Seller info load result: {}",
                sellerInfo.isPresent() ? "FOUND" : "EMPTY");

        return sellerInfo
                .map(this::toDto)
                .orElseGet(SellerInfoDto::new);
    }

    @Transactional
    public void saveSellerInfo(SellerInfoDto dto) {

        User user = requireSeller();
        validateDto(dto);
        log.trace("Seller info: searching existing record");

        Optional<SellerInfo> existing =
                sellerInfoDao.findByUserId(user.getId());

        if (existing.isPresent()) {

            SellerInfo sellerInfo = existing.get();

            updateEntity(sellerInfo, dto);

            log.debug("Seller info save result: {}", "UPDATED");

        } else {

            SellerInfo sellerInfo = new SellerInfo();

            sellerInfo.setUser(user);

            updateEntity(sellerInfo, dto);

            log.trace("Seller info: saving new record");

            sellerInfoDao.save(sellerInfo);

            log.debug("Seller info save result: {}", "CREATED");
        }
    }

    private void validateDto(SellerInfoDto dto) {

        log.trace("Seller info: validating form");

        if (dto == null) {
            log.debug("Seller info save rejected: {}", "EMPTY_FORM");
            throw new IllegalArgumentException("Форма отсутствует");
        }

        Set<ConstraintViolation<SellerInfoDto>> violations =
                validator.validate(dto);

        if (!violations.isEmpty()) {

            log.debug("Seller info save rejected: {}, errors={}",
                    "VALIDATION_FAILED", violations.size());

            throw new ConstraintViolationException(violations);
        }

        log.trace("Seller info: validation passed");
    }

    private User requireSeller() {

        log.trace("Seller info: checking current user");

        Long userId = currentSellerProvider.currentSellerId()
                .orElseThrow(() -> {

                    log.debug("Seller access rejected: {}",
                            "NO_CURRENT_SELLER");

                    return new SellerAccessDeniedException();
                });

        log.trace("Seller info: loading user from database");

        User user = sellerInfoDao.findUserById(userId)
                .orElseThrow(() -> {

                    log.debug("Seller access rejected: {}",
                            "USER_NOT_FOUND");

                    return new SellerAccessDeniedException();
                });

        log.trace("Seller info: checking user role");

        if (user.getRole() != UserRole.SELLER) {

            log.debug("Seller access rejected: {}",
                    "INVALID_ROLE");

            throw new SellerAccessDeniedException();
        }

        return user;
    }

    private SellerInfoDto toDto(SellerInfo sellerInfo) {

        log.trace("Seller info: converting entity to DTO");

        SellerInfoDto dto = new SellerInfoDto();

        dto.setBusinessType(sellerInfo.getBusinessType());
        dto.setBusinessName(sellerInfo.getBusinessName());
        dto.setRegistrationNumber(
                sellerInfo.getRegistrationNumber());
        dto.setPhone(sellerInfo.getPhone());
        dto.setEmail(sellerInfo.getEmail());

        return dto;
    }

    private void updateEntity(SellerInfo sellerInfo,
                              SellerInfoDto dto) {

        log.trace("Seller info: updating entity fields");

        sellerInfo.setBusinessType(dto.getBusinessType());
        sellerInfo.setBusinessName(dto.getBusinessName());
        sellerInfo.setRegistrationNumber(
                dto.getRegistrationNumber());
        sellerInfo.setPhone(dto.getPhone());
        sellerInfo.setEmail(dto.getEmail());
    }
}