package com.humanbooster.cda.springrestexam.controller.dto.spent;

import com.humanbooster.cda.springrestexam.controller.dto.account.AccountShortDTO;

public class SpentByUserDTO {
    private String id;
    private String label;
    private Double amount;
    private AccountShortDTO account;

    public SpentByUserDTO(String id, String label, Double amount, AccountShortDTO account) {
        this.id = id;
        this.label = label;
        this.amount = amount;
        this.account = account;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public AccountShortDTO getAccount() {
        return account;
    }

    public void setAccount(AccountShortDTO account) {
        this.account = account;
    }
}
