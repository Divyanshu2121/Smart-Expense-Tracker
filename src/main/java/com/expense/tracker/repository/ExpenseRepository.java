package com.expense.tracker.repository;

import com.expense.tracker.model.Expense;

import java.util.List;
import java.util.Optional;

public interface ExpenseRepository {
    Expense save(Expense expense);

    Optional<Expense> findById(Long id);

    List<Expense> findAll();

    List<Expense> findByCategory(String category);

    boolean deleteById(Long id);
}