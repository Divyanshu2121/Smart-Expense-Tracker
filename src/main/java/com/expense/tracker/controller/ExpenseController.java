package com.expense.tracker.controller;

import com.expense.tracker.dto.ExpenseRequestDto;
import com.expense.tracker.dto.ExpenseResponseDto;
import com.expense.tracker.dto.ExpenseSummaryDto;
import com.expense.tracker.service.ExpenseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@Validated
@RequestMapping("/api/v1/expenses")
@Tag(name = "Expenses", description = "Expense management operations")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    @Operation(summary = "Create a new expense")
    @ApiResponse(responseCode = "201", description = "Expense created successfully")
    public ResponseEntity<ExpenseResponseDto> createExpense(@Valid @RequestBody ExpenseRequestDto requestDto) {
        ExpenseResponseDto created = expenseService.createExpense(requestDto);
        return ResponseEntity
                .created(URI.create("/api/v1/expenses/" + created.getId()))
                .body(created);
    }

    @GetMapping
    @Operation(summary = "Get all expenses or filter by category")
    @ApiResponse(responseCode = "200", description = "Expenses retrieved successfully")
    public ResponseEntity<List<ExpenseResponseDto>> getExpenses(
            @RequestParam(required = false) String category) {
        List<ExpenseResponseDto> expenses;
        if (category != null && !category.isBlank()) {
            expenses = expenseService.getExpensesByCategory(category);
        } else {
            expenses = expenseService.getAllExpenses();
        }
        return ResponseEntity.ok(expenses);
    }

    @GetMapping("/summary")
    @Operation(summary = "Get expense summary with totals")
    public ResponseEntity<ExpenseSummaryDto> getExpenseSummary() {
        ExpenseSummaryDto summary = expenseService.getExpenseSummary();
        return ResponseEntity.ok(summary);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get an expense by ID")
    @ApiResponse(responseCode = "200")
    @ApiResponse(responseCode = "404", description = "Expense not found")
    public ResponseEntity<ExpenseResponseDto> getExpenseById(@PathVariable @Positive(message = "id must be positive") Long id) {
        ExpenseResponseDto expense = expenseService.getExpenseById(id);
        return ResponseEntity.ok(expense);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an expense")
    @ApiResponse(responseCode = "204", description = "Expense deleted successfully")
    @ApiResponse(responseCode = "404", description = "Expense not found")
    public ResponseEntity<Void> deleteExpense(@PathVariable @Positive(message = "id must be positive") Long id) {
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}
