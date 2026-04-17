package com.example.expense_management.service.impl;

import com.example.expense_management.dto.ExpenseFilterDto;
import com.example.expense_management.dto.ExpenseRequestDto;
import com.example.expense_management.dto.ExpenseResponseDto;
import com.example.expense_management.entity.Expense;
import com.example.expense_management.entity.User;
import com.example.expense_management.exception.ExpenseNotFoundException;
import com.example.expense_management.repository.ExpenseRepository;
import com.example.expense_management.repository.UserRepository;
import com.example.expense_management.service.ExpenseService;
import com.example.expense_management.specification.ExpenseSpecification;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;


    @Override
    public ExpenseResponseDto addExpense(ExpenseRequestDto dto) {
        Expense expense = modelMapper.map(dto, Expense.class);
        User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User Not found"));
        expense.setUser(user);
        Expense savedExpense = expenseRepository.save(expense);
        return modelMapper.map(savedExpense, ExpenseResponseDto.class);
    }

    @Override
    public ExpenseResponseDto getExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id).orElseThrow(() -> new ExpenseNotFoundException("Expense Not Found" + id));
        return modelMapper.map(expense, ExpenseResponseDto.class);
    }


    @Override
    public void deleteExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() ->
                        new ExpenseNotFoundException("Expense not found with id: " + id)
                );
        expenseRepository.delete(expense);

    }
    @Override
    public List<ExpenseResponseDto> getExpenseByUser(Long userId) {
        return expenseRepository.findByUserId(userId).stream().map(expense -> modelMapper.map(expense, ExpenseResponseDto.class)).collect(Collectors.toList());
    }
    @Override
    public ExpenseResponseDto updateExpense(long id, ExpenseRequestDto expenseDto) {
        Expense existingExpense = expenseRepository.findById(id).orElseThrow(() -> new ExpenseNotFoundException("Expense not found with id: " + id));
        modelMapper.map(expenseDto, existingExpense);
        Expense updatedExpense = expenseRepository.save(existingExpense);
        return modelMapper.map(updatedExpense, ExpenseResponseDto.class);
    }

    @Override
    public List<ExpenseResponseDto> getFilteredExpenses(ExpenseFilterDto filterDto) {
        return List.of();
    }


//    public List<ExpenseResponseDto> getFilteredExpenses(ExpenseFilterDto filterDto) {
//        List<Expense> spec = Specification.where(ExpenseSpecification.hasCategory(filterDto.getCategory())).and(ExpenseSpecification.dateBetween(
//                filterDto.getStartDate() != null ? LocalDate.parse(
//                        filterDto.getStartDate()) : null,
//                filterDto.getEndDate() != null ? LocalDate.parse(
//                        filterDto.getEndDate()) : null
//        ));
//
//        return expenseRepository.findAll(spec.map(expense -> modelMapper.map(expense, ExpenseResponseDto.class));
//    }

}
