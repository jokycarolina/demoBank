package com.bank.demo.health;

import com.bank.demo.repository.BankRepository;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class BankRepoHealthIndicator implements HealthIndicator {

    private final BankRepository repo;

    public BankRepoHealthIndicator(BankRepository repo) {
        this.repo = repo;
    }
    @Override
    public Health health() {
        try {
            repo.count(); // toque simple para validar conexión
            return Health.up().withDetail("repository", "reachable").build();
        } catch (Exception e) {
            return Health.down(e).withDetail("repository", "unreachable").build();
        }
    }

}
