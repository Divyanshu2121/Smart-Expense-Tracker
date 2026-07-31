package com.expense.tracker.service;

import com.expense.tracker.dto.ExpenseRequestDto;
import com.expense.tracker.dto.ExpenseResponseDto;
import com.expense.tracker.dto.ExpenseSummaryDto;

import java.util.List;

public interface ExpenseService {
    ExpenseResponseDto createExpense(ExpenseRequestDto requestDto);
    List<ExpenseResponseDto> getAllExpenses();
    ExpenseResponseDto getExpenseById(Long id);
    List<ExpenseResponseDto> getExpensesByCategory(String category);
    void deleteExpense(Long id);
    ExpenseSummaryDto getExpenseSummary();
}
