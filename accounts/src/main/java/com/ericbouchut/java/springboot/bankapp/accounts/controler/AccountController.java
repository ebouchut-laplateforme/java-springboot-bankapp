package com.ericbouchut.java.springboot.bankapp.accounts.controler;

import com.ericbouchut.java.springboot.bankapp.accounts.model.Account;
import com.ericbouchut.java.springboot.bankapp.accounts.repository.AccountRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AccountController {

    private final AccountRepository accountRepository;

    public AccountController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @GetMapping("/account/{customerId}")
    public ResponseEntity<Account> getAccountDetails(@PathVariable("customerId") int customerId) {
        return accountRepository.findByCustomerId(customerId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}