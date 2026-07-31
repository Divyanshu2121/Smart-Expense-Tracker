package com.expense.tracker.mapper;

import com.expense.tracker.dto.ExpenseRequestDto;
import com.expense.tracker.dto.ExpenseResponseDto;
import com.expense.tracker.model.Expense;

import java.util.List;

public final class ExpenseMapper {

    private ExpenseMapper() {
    }

    public static Expense toEntity(ExpenseRequestDto dto) {
        if (dto == null) {
            return null;
        }
        return new Expense(null, dto.getTitle().trim(), dto.getAmount(), dto.getCategory().trim(), dto.getDate());
    }

    public static ExpenseResponseDto toResponseDto(Expense expense) {
        if (expense == null) {
            return null;
        }
        return new ExpenseResponseDto(
                expense.getId(), expense.getTitle(), expense.getAmount(), expense.getCategory(), expense.getDate());
    }

    public static List<ExpenseResponseDto> toResponseDtoList(List<Expense> expenses) {
        return expenses == null ? null : expenses.stream().map(ExpenseMapper::toResponseDto).toList();
    }
}