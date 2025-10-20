package com.bank.demo.service.usecase;

import com.bank.demo.entities.Bank;
import com.bank.demo.exceptions.BankNotFoundException;
import com.bank.demo.ports.BankReadPort;
import com.bank.demo.ports.BankWritePort;
import com.bank.demo.service.validators.BankValidator;
import com.bank.demo.service.validators.Normalizer;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BankUseCaseImpl implements BankUseCase{
    @Autowired
    BankReadPort readPort;
    @Autowired
    BankWritePort writePort;
    @Autowired
    List<BankValidator> validators;
    @Autowired
    List<Normalizer> normalizers;

    @Override
    @Transactional
    public Bank create(Bank bank) {
        validators.forEach(v -> v.validate(bank));
        normalizers.forEach(n -> n.normalize(bank));
        return writePort.save(bank);
    }

    @Override
    public Optional<Bank> getById(Long id) {
        return readPort.findById(id);
    }

    @Override
    public Optional<Bank> getByUid(String uid) {
        return readPort.findByUid(uid);
    }

    @Override
    public List<Bank> list() {
        return readPort.findAll();
    }

    @Override
    @Transactional
    public Bank update(Long id, Bank updated) {
        Bank existing = readPort.findById(id)
                .orElseThrow(() -> new BankNotFoundException("Banco no encontrado id=" + id));
        existing.setName(updated.getName());
        existing.setBranchCode(updated.getBranchCode());
        existing.setBalance(updated.getBalance());
        normalizers.forEach(n -> n.normalize(existing));
        return writePort.save(existing);
    }

    @Override
    @Transactional
    public Bank updateByUid(String uid, Bank updated) {
        Bank existing = readPort.findByUid(uid)
                .orElseThrow(() -> new BankNotFoundException("Banco no encontrado uid=" + uid));
        existing.setName(updated.getName());
        existing.setBranchCode(updated.getBranchCode());
        existing.setBalance(updated.getBalance());
        normalizers.forEach(n -> n.normalize(existing));
        return writePort.save(existing);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Bank existing = readPort.findById(id)
                .orElseThrow(() -> new BankNotFoundException("Banco no encontrado id=" + id));
        writePort.delete(existing);
    }

    @Override
    @Transactional
    public void deleteByUid(String uid) {
        Bank existing = readPort.findByUid(uid)
                .orElseThrow(() -> new BankNotFoundException("Banco no encontrado uid=" + uid));
        writePort.delete(existing);
    }
}
