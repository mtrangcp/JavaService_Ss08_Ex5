package com.btvn.ss8ex5.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stock_orders")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class StockOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String stockCode;
    private Integer quantity;
    private Double price;
    private String orderType;
    private String username;
}