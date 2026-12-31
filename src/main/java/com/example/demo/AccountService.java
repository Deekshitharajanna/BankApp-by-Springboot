package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository) {
        this.repository = repository;
    }

    public Account create(String ownerName) {
        return repository.save(new Account(ownerName));
    }

    public Account get(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found: " + id));
    }

    public List<Account> getAll() {
        return repository.findAll();
    }

    public Account deposit(Long id, BigDecimal amount) {
        Account account = get(id);
        account.deposit(amount);
        return account;
    }

    public Account withdraw(Long id, BigDecimal amount) {
        Account account = get(id);
        if (account.getBalance().compareTo(amount) < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient funds");
        }
        account.withdraw(amount);
        return account;
    }

    public void transfer(Long fromId, Long toId, BigDecimal amount) {
        if (fromId.equals(toId)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Accounts must be different");
        }
        withdraw(fromId, amount);
        deposit(toId, amount);
    }
}