package com.expense.tracker.mapper;

import com.expense.tracker.dto.ExpenseRequestDto;
import com.expense.tracker.dto.ExpenseResponseDto;
import com.expense.tracker.model.Expense;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExpenseMapperTest {

    @Test
    void toEntity_ShouldMapAllFieldsExceptId() {
        ExpenseRequestDto dto = new ExpenseRequestDto(
                "Groceries", new BigDecimal("50.75"), "Food", LocalDate.of(2025, 10, 1));

        Expense entity = ExpenseMapper.toEntity(dto);

        assertNull(entity.getId());
        assertEquals("Groceries", entity.getTitle());
        assertEquals(new BigDecimal("50.75"), entity.getAmount());
        assertEquals("Food", entity.getCategory());
        assertEquals(LocalDate.of(2025, 10, 1), entity.getDate());
    }

    @Test
    void toEntity_ShouldReturnNull_WhenDtoIsNull() {
        assertNull(ExpenseMapper.toEntity(null));
    }

    @Test
    void toResponseDto_ShouldMapAllFields() {
        Expense entity = new Expense(1L, "Groceries", new BigDecimal("50.75"), "Food", LocalDate.of(2025, 10, 1));

        ExpenseResponseDto dto = ExpenseMapper.toResponseDto(entity);

        assertEquals(1L, dto.getId());
        assertEquals("Groceries", dto.getTitle());
        assertEquals(new BigDecimal("50.75"), dto.getAmount());
        assertEquals("Food", dto.getCategory());
        assertEquals(LocalDate.of(2025, 10, 1), dto.getDate());
    }

    @Test
    void toResponseDto_ShouldReturnNull_WhenEntityIsNull() {
        assertNull(ExpenseMapper.toResponseDto(null));
    }

    @Test
    void toResponseDtoList_ShouldMapAllExpenses() {
        Expense e1 = new Expense(1L, "Groceries", new BigDecimal("50.75"), "Food", LocalDate.of(2025, 10, 1));
        Expense e2 = new Expense(2L, "Gas", new BigDecimal("30.00"), "Transport", LocalDate.of(2025, 10, 2));

        List<ExpenseResponseDto> dtos = ExpenseMapper.toResponseDtoList(Arrays.asList(e1, e2));

        assertEquals(2, dtos.size());
        assertEquals(1L, dtos.get(0).getId());
        assertEquals("Groceries", dtos.get(0).getTitle());
        assertEquals(2L, dtos.get(1).getId());
        assertEquals("Gas", dtos.get(1).getTitle());
    }

    @Test
    void toResponseDtoList_ShouldReturnEmptyList_WhenInputIsEmpty() {
        List<ExpenseResponseDto> dtos = ExpenseMapper.toResponseDtoList(Collections.emptyList());
        assertNotNull(dtos);
        assertTrue(dtos.isEmpty());
    }

    @Test
    void toResponseDtoList_ShouldReturnNull_WhenInputIsNull() {
        assertNull(ExpenseMapper.toResponseDtoList(null));
    }
}
