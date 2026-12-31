package com.example.demo;

import jakarta.persistence.OptimisticLockException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    record CreateRequest(String ownerName){ }
    record AmountRequest(BigDecimal amount){ }
    record TransferRequest(Long fromId, Long toId,
                           BigDecimal amount) { }

    private final AccountService service;
    public AccountController(AccountService service){
        this.service=service;
    }

    @PostMapping
    public Account create(@RequestBody CreateRequest request){
        return service.create(request.ownerName());
    }

    @GetMapping
    public List<Account> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Account get(@PathVariable("id") Long id){
        return service.get(id);
    }

    @PostMapping("/{id}/deposit")
    public Account deposit(@PathVariable("id") Long id, @RequestBody AmountRequest request){
        return service.deposit(id,request.amount());
    }

    @PostMapping("/{id}/withdraw")
    public Account withdraw(@PathVariable("id") Long id, @RequestBody AmountRequest request){
        return  service.withdraw(id,request.amount());
    }

    @PostMapping("/transfer")
    public void transfer(@RequestBody TransferRequest request){
        service.transfer(request.fromId(), request.toId(), request.amount());
    }

    @ExceptionHandler(OptimisticLockException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public String conflict(){
        return "Account was updated by another request,Please Retry after sometime";
    }
}
