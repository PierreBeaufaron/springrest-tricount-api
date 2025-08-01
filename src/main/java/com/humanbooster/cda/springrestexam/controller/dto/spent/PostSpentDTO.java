package com.humanbooster.cda.springrestexam.controller.dto.spent;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PostSpentDTO {
    @NotNull
    private String label;
    @NotNull
    @Positive
    private Double amount;

    public PostSpentDTO(String label, Double amount) {
        this.label = label;
        this.amount = amount;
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
}
