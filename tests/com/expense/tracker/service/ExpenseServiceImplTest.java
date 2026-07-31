package com.expense.tracker.service;

import com.expense.tracker.dto.ExpenseRequestDto;
import com.expense.tracker.dto.ExpenseResponseDto;
import com.expense.tracker.dto.ExpenseSummaryDto;
import com.expense.tracker.exception.ExpenseNotFoundException;
import com.expense.tracker.model.Expense;
import com.expense.tracker.repository.ExpenseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceImplTest {

    @Mock
    private ExpenseRepository expenseRepository;

    @Test
    void createExpenseSavesNormalizedDataAndReturnsResponse() {
        ExpenseService service = new ExpenseServiceImpl(expenseRepository);
        ExpenseRequestDto request = new ExpenseRequestDto(" Coffee ", new BigDecimal("4.50"), " Food ", LocalDate.now());
        when(expenseRepository.save(any())).thenReturn(expense(1L, "Coffee", "4.50", "Food"));

        ExpenseResponseDto result = service.createExpense(request);

        ArgumentCaptor<Expense> captor = ArgumentCaptor.forClass(Expense.class);
        verify(expenseRepository).save(captor.capture());
        assertNull(captor.getValue().getId());
        assertEquals("Coffee", captor.getValue().getTitle());
        assertEquals("Food", captor.getValue().getCategory());
        assertEquals(1L, result.getId());
    }

    @Test
    void getAllExpensesMapsRepositoryResults() {
        ExpenseService service = new ExpenseServiceImpl(expenseRepository);
        when(expenseRepository.findAll()).thenReturn(List.of(expense(1L, "Coffee", "4.50", "Food")));

        List<ExpenseResponseDto> result = service.getAllExpenses();

        assertEquals(1, result.size());
        assertEquals("Coffee", result.getFirst().getTitle());
    }

    @Test
    void getAllExpensesReturnsEmptyListWhenRepositoryIsEmpty() {
        ExpenseService service = new ExpenseServiceImpl(expenseRepository);
        when(expenseRepository.findAll()).thenReturn(List.of());

        assertTrue(service.getAllExpenses().isEmpty());
    }

    @Test
    void getExpenseByIdReturnsMappedExpenseWhenFound() {
        ExpenseService service = new ExpenseServiceImpl(expenseRepository);
        when(expenseRepository.findById(1L)).thenReturn(Optional.of(expense(1L, "Coffee", "4.50", "Food")));

        assertEquals("Coffee", service.getExpenseById(1L).getTitle());
    }

    @Test
    void getExpenseByIdThrowsWhenExpenseIsMissing() {
        ExpenseService service = new ExpenseServiceImpl(expenseRepository);
        when(expenseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ExpenseNotFoundException.class, () -> service.getExpenseById(99L));
    }

    @Test
    void getExpensesByCategoryDelegatesCategoryFilter() {
        ExpenseService service = new ExpenseServiceImpl(expenseRepository);
        when(expenseRepository.findByCategory("Food")).thenReturn(List.of(expense(1L, "Coffee", "4.50", "Food")));

        assertEquals("Food", service.getExpensesByCategory("Food").getFirst().getCategory());
        verify(expenseRepository).findByCategory("Food");
    }

    @Test
    void deleteExpenseUsesAtomicRepositoryDeletion() {
        ExpenseService service = new ExpenseServiceImpl(expenseRepository);
        when(expenseRepository.deleteById(1L)).thenReturn(true);

        service.deleteExpense(1L);

        verify(expenseRepository).deleteById(1L);
        verifyNoMoreInteractions(expenseRepository);
    }

    @Test
    void deleteExpenseThrowsWhenAtomicDeletionFails() {
        ExpenseService service = new ExpenseServiceImpl(expenseRepository);
        when(expenseRepository.deleteById(99L)).thenReturn(false);

        assertThrows(ExpenseNotFoundException.class, () -> service.deleteExpense(99L));
    }

    @Test
    void getExpenseSummaryCalculatesOverallAndCategoryTotals() {
        ExpenseService service = new ExpenseServiceImpl(expenseRepository);
        when(expenseRepository.findAll()).thenReturn(List.of(
                expense(1L, "Coffee", "10.00", "Food"),
                expense(2L, "Bus", "20.50", "Transport"),
                expense(3L, "Lunch", "15.00", "Food")
        ));

        ExpenseSummaryDto summary = service.getExpenseSummary();

        assertEquals(new BigDecimal("45.50"), summary.getTotalAmount());
        assertEquals(new BigDecimal("25.00"), summary.getTotalByCategory().get("Food"));
        assertEquals(new BigDecimal("20.50"), summary.getTotalByCategory().get("Transport"));
    }

    @Test
    void getExpenseSummaryReturnsZeroAndNoCategoriesWhenEmpty() {
        ExpenseService service = new ExpenseServiceImpl(expenseRepository);
        when(expenseRepository.findAll()).thenReturn(List.of());

        ExpenseSummaryDto summary = service.getExpenseSummary();

        assertEquals(BigDecimal.ZERO, summary.getTotalAmount());
        assertTrue(summary.getTotalByCategory().isEmpty());
    }

    private Expense expense(Long id, String title, String amount, String category) {
        return new Expense(id, title, new BigDecimal(amount), category, LocalDate.now());
    }
}