package com.humanbooster.cda.springrestexam.entity;

import jakarta.persistence.*;

@Entity
public class Spent {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String label;
    private Double amount;

    @ManyToOne
    private Account account;

    @ManyToOne
    private User user;

    public Spent() {
    }

    public Spent(String label, Double amount, Account account, User user) {
        this.label = label;
        this.amount = amount;
        this.account = account;
        this.user = user;
    }

    public Spent(String id, String label, Double amount, Account account, User user) {
        this.id = id;
        this.label = label;
        this.amount = amount;
        this.account = account;
        this.user = user;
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

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Spent{" +
                "id='" + id + '\'' +
                ", label='" + label + '\'' +
                ", amount=" + amount +
                '}';
    }
}
