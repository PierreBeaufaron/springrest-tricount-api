package com.humanbooster.cda.springrestexam.controller.dto.account;

import java.util.List;
import java.util.Map;

public class AccountBalanceDTO {
    private String accountId;
    private Double totalSpent;
    private Map<String, Double> balanceByUser;
    private List<String> debts;

    public AccountBalanceDTO(String accountId,
                             Double totalSpent,
                             Map<String, Double> balanceByUser,
                             List<String> debts) {
        this.accountId = accountId;
        this.totalSpent = totalSpent;
        this.balanceByUser = balanceByUser;
        this.debts = debts;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public Double getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(Double totalSpent) {
        this.totalSpent = totalSpent;
    }

    public Map<String, Double> getBalanceByUser() {
        return balanceByUser;
    }

    public void setBalanceByUser(Map<String, Double> balanceByUser) {
        this.balanceByUser = balanceByUser;
    }

    public List<String> getDebts() {
        return debts;
    }

    public void setDebts(List<String> debts) {
        this.debts = debts;
    }
}
