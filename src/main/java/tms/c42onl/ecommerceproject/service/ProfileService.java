package tms.c42onl.ecommerceproject.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.dao.UserDao;
import tms.c42onl.ecommerceproject.entity.Role;
import tms.c42onl.ecommerceproject.entity.User;

import java.util.Optional;

@Service
public class ProfileService {

    private static final Logger log = LoggerFactory.getLogger(ProfileService.class);

    private final UserDao userDao;

    public ProfileService(UserDao userDao) {
        this.userDao = userDao;
    }

    @Transactional(readOnly = true)
    public Optional<UserProfileDto> getCurrentUserProfile(String email) {
        log.trace("ProfileService: start loading current user from DB");

        if (email == null || email.isBlank()) {
            log.trace("ProfileService: user identifier is empty");
            return Optional.empty();
        }

        User user = userDao.findByEmail(email);
        if (user == null) {
            log.trace("ProfileService: user not found in DB");
            return Optional.empty();
        }

        log.trace("ProfileService: user loaded, mapping to safe DTO");

        Role role = user.getRole();
        boolean seller = role == Role.SELLER;

        UserProfileDto dto = new UserProfileDto(
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                role != null ? role.name() : "",
                seller
        );

        log.trace("ProfileService: profile DTO ready, seller={}", seller);
        return Optional.of(dto);
    }

    public SellerInfoDto getSellerInfoForModel() {
        log.trace("ProfileService: preparing sellerInfoDto for model");
        return new SellerInfoDto();
    }
}