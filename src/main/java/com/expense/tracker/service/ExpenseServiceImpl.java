package com.expense.tracker.service;

import com.expense.tracker.dto.ExpenseRequestDto;
import com.expense.tracker.dto.ExpenseResponseDto;
import com.expense.tracker.dto.ExpenseSummaryDto;
import com.expense.tracker.exception.ExpenseNotFoundException;
import com.expense.tracker.mapper.ExpenseMapper;
import com.expense.tracker.model.Expense;
import com.expense.tracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseServiceImpl(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Override
    public ExpenseResponseDto createExpense(ExpenseRequestDto requestDto) {
        Expense savedExpense = expenseRepository.save(ExpenseMapper.toEntity(requestDto));
        return ExpenseMapper.toResponseDto(savedExpense);
    }

    @Override
    public List<ExpenseResponseDto> getAllExpenses() {
        return ExpenseMapper.toResponseDtoList(expenseRepository.findAll());
    }

    @Override
    public ExpenseResponseDto getExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException(id));
        return ExpenseMapper.toResponseDto(expense);
    }

    @Override
    public List<ExpenseResponseDto> getExpensesByCategory(String category) {
        return ExpenseMapper.toResponseDtoList(expenseRepository.findByCategory(category));
    }

    @Override
    public void deleteExpense(Long id) {
        if (!expenseRepository.deleteById(id)) {
            throw new ExpenseNotFoundException(id);
        }
    }

    @Override
    public ExpenseSummaryDto getExpenseSummary() {
        List<Expense> expenses = expenseRepository.findAll();
        BigDecimal totalAmount = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        Map<String, BigDecimal> totalsByCategory = expenses.stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.reducing(BigDecimal.ZERO, Expense::getAmount, BigDecimal::add)
                ));
        return new ExpenseSummaryDto(totalAmount, totalsByCategory);
    }
}