package com.example.expense_management.service;

import com.example.expense_management.dto.ExpenseFilterDto;
import com.example.expense_management.dto.ExpenseRequestDto;
import com.example.expense_management.dto.ExpenseResponseDto;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ExpenseService {
    ExpenseResponseDto addExpense(ExpenseRequestDto dto);
    ExpenseResponseDto getExpenseById(Long id);
    void deleteExpenseById(Long id);

    ExpenseResponseDto updateExpense(long id, ExpenseRequestDto expenseDto);

    List<ExpenseResponseDto> getFilteredExpenses(ExpenseFilterDto filterDto);
    List<ExpenseResponseDto> getExpenseByUser(Long userId);
}

