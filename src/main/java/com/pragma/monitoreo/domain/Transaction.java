package com.pragma.monitoreo.domain;

import lombok.Data;

@Data
public class Transaction {
    private String id;
    private double amount;
    private String date;
    private String type;
    private String status;
}