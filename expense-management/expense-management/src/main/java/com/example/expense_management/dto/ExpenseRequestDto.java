package com.example.expense_management.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

@Data
public class ExpenseRequestDto {
    private Long userId;
    @NotBlank
    private String description;

    @Positive(message = "Amount must be grater than 0")
    private Float amount;
    private String category;
    private String date;
}
