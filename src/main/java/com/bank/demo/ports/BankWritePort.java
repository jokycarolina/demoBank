package com.bank.demo.ports;

import com.bank.demo.entities.Bank;

public interface BankWritePort {
    Bank save(Bank bank);
    void delete(Bank bank);
}
