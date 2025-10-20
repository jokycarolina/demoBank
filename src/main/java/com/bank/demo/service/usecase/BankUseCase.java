package com.bank.demo.service.usecase;

import com.bank.demo.entities.Bank;

import java.util.List;
import java.util.Optional;

public interface BankUseCase {
    Bank create(Bank bank);
    Optional<Bank> getById(Long id);
    Optional<Bank> getByUid(String uid);
    List<Bank> list();
    Bank update(Long id, Bank updated);
    Bank updateByUid(String uid, Bank updated);
    void deleteById(Long id);
    void deleteByUid(String uid);
}
