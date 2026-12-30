package tms.c42onl.ecommerceproject.dto;

public class UserProfileDto {

    private final String email;
    private final String firstName;
    private final String lastName;
    private final String role;
    private final boolean seller;

    public UserProfileDto(String email,
                          String firstName,
                          String lastName,
                          String role,
                          boolean seller) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.seller = seller;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getRole() {
        return role;
    }

    public boolean isSeller() {
        return seller;
    }

    public String getRoleDisplayName() {
        if ("SELLER".equalsIgnoreCase(role)) {
            return "Продавец";
        }
        if ("BUYER".equalsIgnoreCase(role)) {
            return "Покупатель";
        }
        return role;
    }

    @Override
    public String toString() {
        return "UserProfileDto{role='" + role + "', seller=" + seller + '}';
    }
}