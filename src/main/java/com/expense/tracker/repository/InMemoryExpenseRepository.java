package com.expense.tracker.repository;

import com.expense.tracker.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class InMemoryExpenseRepository implements ExpenseRepository {

    private final Map<Long, Expense> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    @Override
    public Expense save(Expense expense) {
        long id = expense.getId() == null
                ? idGenerator.incrementAndGet()
                : expense.getId();
        idGenerator.accumulateAndGet(id, Math::max);

        Expense savedExpense = copyOf(expense, id);
        store.put(id, savedExpense);
        return copyOf(savedExpense, id);
    }

    @Override
    public Optional<Expense> findById(Long id) {
        return Optional.ofNullable(store.get(id))
                .map(expense -> copyOf(expense, expense.getId()));
    }

    @Override
    public List<Expense> findAll() {
        return store.values().stream()
                .sorted(Comparator.comparing(Expense::getId))
                .map(expense -> copyOf(expense, expense.getId()))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    @Override
    public List<Expense> findByCategory(String category) {
        return store.values().stream()
                .filter(expense -> expense.getCategory().equalsIgnoreCase(category))
                .sorted(Comparator.comparing(Expense::getId))
                .map(expense -> copyOf(expense, expense.getId()))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return store.remove(id) != null;
    }

    private Expense copyOf(Expense expense, long id) {
        return new Expense(id, expense.getTitle(), expense.getAmount(), expense.getCategory(), expense.getDate());
    }
}