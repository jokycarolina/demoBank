package com.bank.demo.controller;

import com.bank.demo.dto.RequestBankDTO;
import com.bank.demo.dto.ResponseBankDTO;
import com.bank.demo.entities.Bank;
import com.bank.demo.mapper.BankMapper;
import com.bank.demo.service.self.InternalBankClient;
import com.bank.demo.service.usecase.BankUseCase;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/banks")
@Tag(name = "bank", description = "CRUD sobre entidades bancarias")
public class MainController {

    @Autowired
    private BankUseCase bankUseCase;

    @Autowired
    private BankMapper bankMapper;

    @Autowired
    private InternalBankClient selfClient;

    // ---------- CREATE ----------
    @PostMapping
    public ResponseEntity<ResponseBankDTO> create(@Valid @RequestBody RequestBankDTO dto) {
        Bank entity = bankMapper.toEntity(dto);
        Bank saved = bankUseCase.create(entity);
        return ResponseEntity.ok(bankMapper.toDto(saved));
    }

    // ---------- READ (por ID) ----------
    @GetMapping("/{id}")
    public ResponseEntity<ResponseBankDTO> getById(@PathVariable Long id) {
        return bankUseCase.getById(id)
                .map(bankMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------- READ (por UID) ----------
    @GetMapping("/uid/{uid}")
    public ResponseEntity<ResponseBankDTO> getByUid(@PathVariable String uid) {
        return bankUseCase.getByUid(uid)
                .map(bankMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ---------- LIST ----------
    @GetMapping
    public ResponseEntity<List<ResponseBankDTO>> listAll() {
        List<Bank> banks = bankUseCase.list();
        return ResponseEntity.ok(bankMapper.toDtoList(banks));
    }

    // ---------- UPDATE (por ID) ----------
    @PutMapping("/{id}")
    public ResponseEntity<ResponseBankDTO> updateById(
            @PathVariable Long id,
            @Valid @RequestBody RequestBankDTO dto) {

        Bank updatedEntity = bankMapper.toEntity(dto);
        Bank updated = bankUseCase.update(id, updatedEntity);
        return ResponseEntity.ok(bankMapper.toDto(updated));
    }

    // ---------- UPDATE (por UID) ----------
    @PutMapping("/uid/{uid}")
    public ResponseEntity<ResponseBankDTO> updateByUid(
            @PathVariable String uid,
            @Valid @RequestBody RequestBankDTO dto) {

        Bank updatedEntity = bankMapper.toEntity(dto);
        Bank updated = bankUseCase.updateByUid(uid, updatedEntity);
        return ResponseEntity.ok(bankMapper.toDto(updated));
    }

    // ---------- DELETE (por ID) ----------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        bankUseCase.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ---------- DELETE (por UID) ----------
    @DeleteMapping("/uid/{uid}")
    public ResponseEntity<Void> deleteByUid(@PathVariable String uid) {
        bankUseCase.deleteByUid(uid);
        return ResponseEntity.noContent().build();
    }

    // ---------- SELF-CALL (por ID) ----------
    @GetMapping("/self/{id}")
    public ResponseEntity<ResponseBankDTO> selfCallById(@PathVariable Long id) {
        return ResponseEntity.ok(selfClient.getById(id));
    }

    // ---------- SELF-CALL (por UID) ----------
    @GetMapping("/self/uid/{uid}")
    public ResponseEntity<ResponseBankDTO> selfCallByUid(@PathVariable String uid) {
        return ResponseEntity.ok(selfClient.getByUid(uid));
    }
}
