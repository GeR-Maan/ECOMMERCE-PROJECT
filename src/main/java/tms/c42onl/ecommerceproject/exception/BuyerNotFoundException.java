package tms.c42onl.ecommerceproject.exception;

public class BuyerNotFoundException extends RuntimeException    {
    public BuyerNotFoundException() {
        super("Buyer not found");
    }
}
