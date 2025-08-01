package com.humanbooster.cda.springrestexam.controller.dto.spent;

import com.humanbooster.cda.springrestexam.controller.dto.user.UserShortDTO;

public class SpentByAccountDTO {
    private String id;
    private String label;
    private Double amount;
    private UserShortDTO user;

    public SpentByAccountDTO() {
    }

    public SpentByAccountDTO(String id, String label, Double amount, UserShortDTO user) {
        this.id = id;
        this.label = label;
        this.amount = amount;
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

    public UserShortDTO getUser() {
        return user;
    }

    public void setUser(UserShortDTO user) {
        this.user = user;
    }
}
