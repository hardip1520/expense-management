package com.example.expense_management.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class ExpenseResponseDto {
    private Long  id;
    private String description;
    private Float amount;
    private String category;
    private String date;
}
