package com.bank.demo.mapper;

import com.bank.demo.dto.RequestBankDTO;
import com.bank.demo.dto.ResponseBankDTO;
import com.bank.demo.entities.Bank;
import org.mapstruct.*;
import java.util.List;

@Mapper(componentModel = "spring")
public interface BankMapper {
    ResponseBankDTO toDto(Bank entity);
    List<ResponseBankDTO> toDtoList(List<Bank> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "uid", ignore = true)
    Bank toEntity(RequestBankDTO dto);

    @AfterMapping
    default void normalize(@MappingTarget Bank bank) {
        if (bank.getName() != null) bank.setName(bank.getName().trim());
        if (bank.getBranchCode() != null) bank.setBranchCode(bank.getBranchCode().trim().toUpperCase());
    }
}
