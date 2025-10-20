package com.bank.demo.service.validators;

import com.bank.demo.entities.Bank;
import org.springframework.stereotype.Component;

@Component
public class TrimUppercaseNormalizer implements Normalizer{

    @Override
    public void normalize(Bank b) {
        if (b.getName() != null) b.setName(b.getName().trim());
        if (b.getBranchCode() != null) b.setBranchCode(b.getBranchCode().trim().toUpperCase());
    }
}
