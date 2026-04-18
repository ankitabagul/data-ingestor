package com.lsg.payment.ingestor.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    private String accountId;

    private String accountName;
    private String accountType;
    private String status;
    private String currency;
    private LocalDate openedDate;
}