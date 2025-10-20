package com.bank.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ResponseBankDTO {
    private Long id;
    private String uid;
    private String name;
    private String branchCode;
    private BigDecimal balance;
}