package com.expense.tracker.repository;

import com.expense.tracker.model.Expense;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryExpenseRepositoryTest {

    private InMemoryExpenseRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryExpenseRepository();
    }

    @Test
    void saveAssignsMonotonicallyIncreasingIds() {
        Expense first = repository.save(expense("Lunch", "15.50", "Food"));
        Expense second = repository.save(expense("Bus", "2.50", "Transport"));

        assertEquals(1L, first.getId());
        assertEquals(2L, second.getId());
    }

    @Test
    void saveKeepsIdSequenceCorrectAfterExplicitId() {
        repository.save(new Expense(10L, "Imported", new BigDecimal("7.00"), "Other", LocalDate.now()));

        assertEquals(11L, repository.save(expense("Lunch", "15.50", "Food")).getId());
    }

    @Test
    void findByIdReturnsEmptyForUnknownId() {
        assertTrue(repository.findById(999L).isEmpty());
    }

    @Test
    void findAllReturnsExpensesSortedById() {
        repository.save(new Expense(5L, "Later", new BigDecimal("3.00"), "Other", LocalDate.now()));
        repository.save(new Expense(2L, "Earlier", new BigDecimal("2.00"), "Other", LocalDate.now()));

        assertEquals(List.of(2L, 5L), repository.findAll().stream().map(Expense::getId).toList());
    }

    @Test
    void findByCategoryIsCaseInsensitiveAndSorted() {
        repository.save(expense("Lunch", "15.50", "Food"));
        repository.save(expense("Dinner", "25.00", "food"));
        repository.save(expense("Bus", "2.50", "Transport"));

        List<Expense> result = repository.findByCategory("FOOD");

        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(item -> item.getCategory().equalsIgnoreCase("food")));
        assertEquals(List.of(1L, 2L), result.stream().map(Expense::getId).toList());
    }

    @Test
    void deleteByIdReturnsWhetherAnExpenseWasRemoved() {
        Expense saved = repository.save(expense("Lunch", "15.50", "Food"));

        assertTrue(repository.deleteById(saved.getId()));
        assertFalse(repository.deleteById(saved.getId()));
        assertTrue(repository.findById(saved.getId()).isEmpty());
    }

    @Test
    void repositoryDoesNotExposeItsMutableStoredObjects() {
        Expense input = expense("Lunch", "15.50", "Food");
        Expense saved = repository.save(input);
        saved.setTitle("Changed outside repository");

        Expense retrieved = repository.findById(saved.getId()).orElseThrow();

        assertEquals("Lunch", retrieved.getTitle());
    }

    private Expense expense(String title, String amount, String category) {
        return new Expense(null, title, new BigDecimal(amount), category, LocalDate.now());
    }
}