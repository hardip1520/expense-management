package com.example.expense_management.controller;

import com.example.expense_management.dto.ExpenseFilterDto;
import com.example.expense_management.dto.ExpenseRequestDto;
import com.example.expense_management.dto.ExpenseResponseDto;
import com.example.expense_management.entity.Expense;
import com.example.expense_management.entity.User;
import com.example.expense_management.repository.ExpenseRepository;
import com.example.expense_management.repository.UserRepository;
import com.example.expense_management.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/expenses")
public class ExpenseController {


    private final ExpenseService expenseService;


    @PostMapping
    public ResponseEntity<ExpenseResponseDto> addExpense(@Valid @RequestBody ExpenseRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(expenseService.addExpense(dto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDto> getExpenseById(@PathVariable long id){
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDto> updateExpenseById(@PathVariable long id, @Valid @RequestBody ExpenseRequestDto expenseDto){
        return ResponseEntity.ok(expenseService.updateExpense(id, expenseDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpenseById(@PathVariable long id){
        expenseService.deleteExpenseById(id);
        return ResponseEntity.ok("Expense Deleted");
    }

    @GetMapping("/filter")
    public ResponseEntity<List<ExpenseResponseDto>> filterExpenses(ExpenseFilterDto filterDto){
        return ResponseEntity.ok(expenseService.getFilteredExpenses(filterDto));
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExpenseResponseDto>> getExpensesByUser(@PathVariable long userId){
        return ResponseEntity.ok(expenseService.getExpenseByUser(userId));
    }

}
