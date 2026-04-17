package com.example.expense_management.repository;

import com.example.expense_management.dto.ExpenseResponseDto;
import com.example.expense_management.entity.Expense;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long>, JpaSpecificationExecutor<Expense>{
    List<Expense> findByUserId(Long userId);

}
