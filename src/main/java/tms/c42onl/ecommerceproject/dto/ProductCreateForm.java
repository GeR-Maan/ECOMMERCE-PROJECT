package tms.c42onl.ecommerceproject.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductCreateForm {
    @NotBlank(message = "Укажите название товара")
    @Size(max = 200, message = "Название не должно быть длиннее 200 символов")
    private String title;
    @Size(max = 2000, message = "Описание не должно быть длиннее 2000 символов")
    private String description;
    @NotNull(message = "Укажите цену")
    @DecimalMin(value = "0.01", message = "Цена должна быть больше 0")
    private BigDecimal price;
    private String imageUrl;
    private boolean published = true;
    @NotNull(message = "Выберите раздел каталога")
    private Long categoryId;
}
