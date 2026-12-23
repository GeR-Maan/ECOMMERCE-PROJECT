package tms.c42onl.ecommerceproject.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import tms.c42onl.ecommerceproject.model.UserRole;

@Slf4j
@Service
public class RoleAccessService {
    public boolean canPublishProduct(UserRole role) {
        String operation = "PUBLISH_PRODUCT";
        log.trace("Starting access check for operation={}", operation);

        if (role == null) {
            log.trace("Role is null during check for operation={}", operation);
            log.debug("Access denied for operation={} due to missing role", operation);
            return false;
        }
        log.trace("Evaluating role={} against rule for operation={}", role, operation);
        boolean allowed = role == UserRole.SELLER;
        log.trace("Rule evaluation completed for operation={} with result={}", operation, allowed);
        log.debug("Access check result for operation={} and role={}: {}", operation, role, allowed);
        return allowed;
    }
    public boolean isSeller(UserRole role){
        log.trace("Checking if role={} is SELLER", role);
        boolean result = role == UserRole.SELLER;
        log.debug("Role check for SELLER completed: role={}, result={}", role, result);
        return result;
    }
    public boolean isBuyer(UserRole role){
        log.trace("Checking if role={} is BUYER", role);
        boolean result = role == UserRole.BUYER;
        log.debug("Role check for BUYER completed: role={}, result={}", role, result);
        return result;
    }
}
