package com.btvn.ss8ex5.repository;

import com.btvn.ss8ex5.model.entity.AccountBalance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountBalanceRepository extends JpaRepository<AccountBalance, Long> {
}
