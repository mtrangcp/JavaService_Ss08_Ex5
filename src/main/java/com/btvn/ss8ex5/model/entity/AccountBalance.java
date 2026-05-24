package com.btvn.ss8ex5.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "account_balances")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AccountBalance {
    @Id
    private String username;
    private Double cashAvailable;
}