package com.bank.demo.service.validators;

import com.bank.demo.entities.Bank;
import com.bank.demo.exceptions.DuplicateBankException;

import com.bank.demo.ports.BankReadPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DuplicateValidator implements BankValidator{
    private final BankReadPort readPort;
    @Override
    public void validate(Bank bank) {
        if (readPort.existsByName(bank.getName()) || readPort.existsByBranchCode(bank.getBranchCode())) {
            throw new DuplicateBankException("Banco duplicado: " + bank.getName());
        }
    }
}
