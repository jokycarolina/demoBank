package com.bank.demo;


import com.bank.demo.controller.MainController;
import com.bank.demo.dto.ResponseBankDTO;
import com.bank.demo.entities.Bank;
import com.bank.demo.mapper.BankMapper;
import com.bank.demo.service.self.InternalBankClient;
import com.bank.demo.service.usecase.BankUseCase;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Optional;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MainController.class)
public class MainControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private BankUseCase bankUseCase;

    @MockitoBean
    private BankMapper bankMapper;

    @MockitoBean
    private InternalBankClient selfClient;


    @Test
    void getById_ok() throws Exception {
        Bank bank = new Bank(1L, "uid-123", "Demo Bank", "BR001", new BigDecimal("10.00"));
        ResponseBankDTO dto = new ResponseBankDTO(1L, "uid-123", "Demo Bank", "BR001", new BigDecimal("10.00"));

        Mockito.when(bankUseCase.getById(1L)).thenReturn(Optional.of(bank));
        Mockito.when(bankMapper.toDto(bank)).thenReturn(dto);

        mvc.perform(get("/banks/1").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.uid", is("uid-123")))
                .andExpect(jsonPath("$.name", is("Demo Bank")))
                .andExpect(jsonPath("$.branchCode", is("BR001")));
    }

    @Test
    void getById_notFound() throws Exception {
        Mockito.when(bankUseCase.getById(99L)).thenReturn(Optional.empty());

        mvc.perform(get("/banks/99").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

}
