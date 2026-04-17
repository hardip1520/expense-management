package com.example.expense_management.specification;

import com.example.expense_management.entity.Expense;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class ExpenseSpecification {
    public static Specification<Expense> hasCategory(String category){
        return(root, query,cb) -> category == null ? null :cb.equal(root.get("category"),category);

    }
    public static Specification<Expense> dateBetween(LocalDate start, LocalDate end){
        return(root, query, criteriaBuilder) -> {
               if(start==null || end==null) return null;
               return criteriaBuilder.between(root.get("date"),start,end);
        };
    }

}
