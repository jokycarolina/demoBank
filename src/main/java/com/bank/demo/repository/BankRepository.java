package com.bank.demo.repository;

import com.bank.demo.entities.Bank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BankRepository  extends JpaRepository<Bank, Long> {

    Optional<Bank> findByUid(String uid);
    boolean existsByName(String name);
    boolean existsByBranchCode(String branchCode);
}
