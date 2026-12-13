package tms.c42onl.ecommerceproject.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import tms.c42onl.ecommerceproject.entity.enums.BusinessType;

@Getter
@Setter
@NoArgsConstructor
public class SellerInfoDto {

    private BusinessType businessType;

    private String businessName;

    private String registrationNumber;

    private String phone;

    private String email;
}