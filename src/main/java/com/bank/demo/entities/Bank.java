package com.bank.demo.entities;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "BANKS",
        indexes = {
                @Index(name = "ix_bank_uid", columnList = "uid", unique = true),
                @Index(name = "ix_bank_name", columnList = "name", unique = true),
                @Index(name = "ix_bank_branch", columnList = "branchCode", unique = true)
        })
public class Bank {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, updatable = false)
    private String uid;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false, unique = true)
    private String branchCode;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @PrePersist
    public void generateUid() {
        if (uid == null || uid.isBlank()) {
            uid = UUID.randomUUID().toString();
        }
    }
}