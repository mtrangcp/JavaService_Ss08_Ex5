package com.btvn.ss8ex5.config;

import com.btvn.ss8ex5.model.entity.AccountBalance;
import com.btvn.ss8ex5.repository.AccountBalanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final AccountBalanceRepository repository;

    @Bean
    CommandLineRunner initStockDatabase() {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new AccountBalance("hoangnv", 15000000.0));
                System.out.println(">>>>> [DataInit] Đã nạp tài khoản mẫu hoangnv: 15,000,000 VND <<<<<");
            }
        };
    }
}