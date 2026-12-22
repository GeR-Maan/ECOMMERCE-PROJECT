package tms.c42onl.ecommerceproject.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import tms.c42onl.ecommerceproject.entity.enums.BusinessType;

@Getter
@Setter
@NoArgsConstructor
public class SellerInfoDto {

    @NotNull(message = "Выберите тип продавца")
    private BusinessType businessType;

    @NotBlank(message = "Введите наименование")
    @Size(max = 255, message = "Максимум 255 символов")
    private String businessName;

    @NotBlank(message = "Введите регистрационный номер")
    @Size(max = 50, message = "Максимум 50 символов")
    private String registrationNumber;

    @NotBlank(message = "Введите номер телефона")
    @Size(max = 30, message = "Максимум 30 символов")
    private String phone;

    @NotBlank(message = "Введите электронную почту")
    @Email(message = "Некорректный email")
    @Size(max = 255, message = "Максимум 255 символов")
    private String email;
}