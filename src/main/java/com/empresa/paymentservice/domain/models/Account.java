package com.empresa.paymentservice.domain.models;

import java.math.BigDecimal;

/**
 * Account
 */
public class Account {

    private Long id;
    private BigDecimal amount;
    private String type;
    private Long userId;

    public Account() {
    }

    public Account(Long id, BigDecimal amount, String type, Long userId) {
        this.id = id;
        this.amount = amount;
        this.type = type;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public Long getUserId() {
        return userId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

}