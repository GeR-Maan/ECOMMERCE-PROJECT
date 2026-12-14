package tms.c42onl.ecommerceproject.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tms.c42onl.ecommerceproject.dao.SellerInfoDao;
import tms.c42onl.ecommerceproject.dto.SellerInfoDto;
import tms.c42onl.ecommerceproject.entity.SellerInfo;

@Slf4j
@Service
@RequiredArgsConstructor
public class SellerInfoService {

    private final SellerInfoDao sellerInfoDao;

    private SellerInfoDto toDto(SellerInfo sellerInfo) {

        log.trace("Seller info: converting entity to DTO");

        SellerInfoDto dto = new SellerInfoDto();

        dto.setBusinessType(sellerInfo.getBusinessType());
        dto.setBusinessName(sellerInfo.getBusinessName());
        dto.setRegistrationNumber(sellerInfo.getRegistrationNumber());
        dto.setPhone(sellerInfo.getPhone());
        dto.setEmail(sellerInfo.getEmail());

        return dto;
    }

    private void updateEntity(SellerInfo sellerInfo,
                              SellerInfoDto dto) {

        log.trace("Seller info: updating entity fields");

        sellerInfo.setBusinessType(dto.getBusinessType());
        sellerInfo.setBusinessName(dto.getBusinessName());
        sellerInfo.setRegistrationNumber(dto.getRegistrationNumber());
        sellerInfo.setPhone(dto.getPhone());
        sellerInfo.setEmail(dto.getEmail());
    }
}