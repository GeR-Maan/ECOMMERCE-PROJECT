package tms.c42onl.ecommerceproject.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tms.c42onl.ecommerceproject.dao.AccountDAO;
import tms.c42onl.ecommerceproject.entity.Role;
import tms.c42onl.ecommerceproject.entity.User;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

        @Mock
        AccountDAO accountDAO;

        @InjectMocks
        AccountService accountService;

        @Test
        void deleteAccount() {
            User user = new User(
                    1L,
                    "test@gmail.com",
                    "test",
                    "test",
                    "test",
                    LocalDate.now(),
                    Role.BUYER
            );

            String message = accountService.deleteAccount(user);

            verify(accountDAO).deleteAccount(user);
            assertNotNull(message);
            assertEquals("Account deleted", message);
        }
}