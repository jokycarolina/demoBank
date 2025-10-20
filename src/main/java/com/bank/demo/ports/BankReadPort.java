package com.bank.demo.ports;

import com.bank.demo.entities.Bank;

import java.util.List;
import java.util.Optional;

public interface BankReadPort {
    Optional<Bank> findById(Long id);
    Optional<Bank> findByUid(String uid);
    List<Bank> findAll();
    boolean existsByName(String name);
    boolean existsByBranchCode(String branchCode);
}
