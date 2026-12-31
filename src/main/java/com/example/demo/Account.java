package com.example.demo;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Account {
    @Id
    @GeneratedValue
    private Long id;
    private String ownerName;
    private BigDecimal balance=BigDecimal.ZERO;

    protected Account(){ }

    public Account(String ownerName){
        this.ownerName=ownerName;
    }

    public void deposit(BigDecimal amount){
        balance=balance.add(amount);
    }
    public void withdraw(BigDecimal amount){
        balance=balance.subtract(amount);
    }
    public Long getId(){
        return id;
    }
    public String getOwnerName(){
        return ownerName;
    }
    public BigDecimal getBalance(){
        return balance;
    }
}
