package com.example.expense_management.exception;

public class ExpenseNotFoundException extends RuntimeException{
    public ExpenseNotFoundException(String s) {
        super(s);
    }
}
