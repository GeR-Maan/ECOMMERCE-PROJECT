package tms.c42onl.ecommerceproject.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tms.c42onl.ecommerceproject.dao.AccountDAO;
import tms.c42onl.ecommerceproject.entity.User;

import java.util.Optional;

@Slf4j
@Service
@Transactional
public class AccountService implements UserDetailsService {

    @Autowired
    private AccountDAO accountDAO;

    public String deleteAccount(User user) {
        accountDAO.deleteAccount(user);
        return "Аккаунт удален";
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        Optional<User> account = accountDAO.findAccountByEmail(email);
        if (account.isEmpty()) {
            throw new UsernameNotFoundException("Пользователь не найден");
        }
        return account.get();
    }
}