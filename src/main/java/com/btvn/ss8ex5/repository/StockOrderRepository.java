package com.btvn.ss8ex5.repository;

import com.btvn.ss8ex5.model.entity.StockOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockOrderRepository extends JpaRepository<StockOrder, Long> {
}
