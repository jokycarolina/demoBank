package com.bank.demo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RequestBankDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String branchCode;

    @NotNull
    @DecimalMin(value = "0.00")
    private BigDecimal balance;
}