package com.bank.demo.adapters;

import com.bank.demo.entities.Bank;
import com.bank.demo.ports.BankReadPort;
import com.bank.demo.ports.BankWritePort;
import com.bank.demo.repository.BankRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
@RequiredArgsConstructor
public class BankRepositoryAdapter implements BankReadPort, BankWritePort {

   @Autowired
   BankRepository repository;

    // ---------- READ PORT ----------
    @Override
    public Optional<Bank> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<Bank> findByUid(String uid) {
        return repository.findByUid(uid);
    }

    @Override
    public List<Bank> findAll() {
        return repository.findAll();
    }

    @Override
    public boolean existsByName(String name) {
        return repository.existsByName(name);
    }

    @Override
    public boolean existsByBranchCode(String branchCode) {
        return repository.existsByBranchCode(branchCode);
    }

    // ---------- WRITE PORT ----------
    @Override
    public Bank save(Bank bank) {
        return repository.save(bank);
    }

    @Override
    public void delete(Bank bank) {
        repository.delete(bank);
    }
}
