package com.example.expense_management.dto;

import lombok.Data;

@Data
public class ExpenseFilterDto {
    private String category;
    private String startDate;
    private String endDate;
    private int page = 0;
    private int size = 5;
    private String sortBy = "Date";
}
