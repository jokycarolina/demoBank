package com.bank.demo.service.self;

import com.bank.demo.dto.ResponseBankDTO;

public interface InternalBankClient {
    ResponseBankDTO getById(Long id);
    ResponseBankDTO getByUid(String uid);
}
