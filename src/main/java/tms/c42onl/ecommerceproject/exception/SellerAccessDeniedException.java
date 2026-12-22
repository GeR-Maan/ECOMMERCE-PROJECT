package tms.c42onl.ecommerceproject.exception;

public class SellerAccessDeniedException
        extends RuntimeException {

    public SellerAccessDeniedException() {
        super("Доступ разрешён только продавцам");
    }
}