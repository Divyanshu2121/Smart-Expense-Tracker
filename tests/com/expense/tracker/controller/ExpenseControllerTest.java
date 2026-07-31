package com.expense.tracker.controller;

import com.expense.tracker.dto.ExpenseRequestDto;
import com.expense.tracker.dto.ExpenseResponseDto;
import com.expense.tracker.dto.ExpenseSummaryDto;
import com.expense.tracker.exception.ExpenseNotFoundException;
import com.expense.tracker.service.ExpenseService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ExpenseController.class)
class ExpenseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ExpenseService expenseService;

    private ExpenseRequestDto createValidRequest() {
        return new ExpenseRequestDto("Lunch", new BigDecimal("15.50"), "Food", LocalDate.now());
    }

    private ExpenseResponseDto createSampleResponse(Long id) {
        return new ExpenseResponseDto(id, "Lunch", new BigDecimal("15.50"), "Food", LocalDate.now());
    }

    @Test
    void createExpense_ShouldReturn201_WhenValidRequest() throws Exception {
        ExpenseRequestDto request = createValidRequest();
        ExpenseResponseDto response = createSampleResponse(1L);

        when(expenseService.createExpense(any(ExpenseRequestDto.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/v1/expenses/1"))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Lunch"))
                .andExpect(jsonPath("$.amount").value(15.50));
    }

    @Test
    void createExpense_ShouldReturn400_WhenTitleIsBlank() throws Exception {
        ExpenseRequestDto request = new ExpenseRequestDto("", new BigDecimal("15.50"), "Food", LocalDate.now());

        mockMvc.perform(post("/api/v1/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.title").exists());
    }

    @Test
    void createExpense_ShouldReturn400_WhenAmountIsNegative() throws Exception {
        ExpenseRequestDto request = new ExpenseRequestDto("Lunch", new BigDecimal("-5.00"), "Food", LocalDate.now());

        mockMvc.perform(post("/api/v1/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.amount").exists());
    }

    @Test
    void createExpense_ShouldReturn400_WhenDateIsInFuture() throws Exception {
        ExpenseRequestDto request = new ExpenseRequestDto("Lunch", new BigDecimal("15.50"), "Food",
                LocalDate.now().plusDays(1));

        mockMvc.perform(post("/api/v1/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.date").exists());
    }

    @Test
    void createExpense_ShouldReturn400_WhenCategoryIsBlank() throws Exception {
        ExpenseRequestDto request = new ExpenseRequestDto("Lunch", new BigDecimal("15.50"), "", LocalDate.now());

        mockMvc.perform(post("/api/v1/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.category").exists());
    }

    @Test
    void createExpense_ShouldReturn400_WhenAmountIsNull() throws Exception {
        ExpenseRequestDto request = new ExpenseRequestDto("Lunch", null, "Food", LocalDate.now());

        mockMvc.perform(post("/api/v1/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.fieldErrors.amount").exists());
    }

    @Test
    void getAllExpenses_ShouldReturn200_WithExpenseList() throws Exception {
        List<ExpenseResponseDto> expenses = List.of(createSampleResponse(1L), createSampleResponse(2L));
        when(expenseService.getAllExpenses()).thenReturn(expenses);

        mockMvc.perform(get("/api/v1/expenses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));
    }

    @Test
    void getAllExpenses_ShouldReturn200_WithEmptyList() throws Exception {
        when(expenseService.getAllExpenses()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/v1/expenses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void getExpensesByCategory_ShouldReturn200_WithFilteredList() throws Exception {
        ExpenseResponseDto response = createSampleResponse(1L);
        when(expenseService.getExpensesByCategory("Food")).thenReturn(List.of(response));

        mockMvc.perform(get("/api/v1/expenses").param("category", "Food"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].category").value("Food"));
    }

    @Test
    void getExpenseById_ShouldReturn200_WhenExists() throws Exception {
        ExpenseResponseDto response = createSampleResponse(1L);
        when(expenseService.getExpenseById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/v1/expenses/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Lunch"));
    }

    @Test
    void getExpenseById_ShouldReturn404_WhenNotExists() throws Exception {
        when(expenseService.getExpenseById(999L)).thenThrow(new ExpenseNotFoundException(999L));

        mockMvc.perform(get("/api/v1/expenses/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Expense not found with id: 999"));
    }

    @Test
    void deleteExpense_ShouldReturn204_WhenExists() throws Exception {
        mockMvc.perform(delete("/api/v1/expenses/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteExpense_ShouldReturn404_WhenNotExists() throws Exception {
        doThrow(new ExpenseNotFoundException(999L)).when(expenseService).deleteExpense(999L);

        mockMvc.perform(delete("/api/v1/expenses/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void getExpenseSummary_ShouldReturn200_WithSummary() throws Exception {
        Map<String, BigDecimal> categoryTotals = Map.of("Food", new BigDecimal("30.50"), "Transport", new BigDecimal("10.00"));
        ExpenseSummaryDto summary = new ExpenseSummaryDto(new BigDecimal("40.50"), categoryTotals);

        when(expenseService.getExpenseSummary()).thenReturn(summary);

        mockMvc.perform(get("/api/v1/expenses/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalAmount").value(40.50))
                .andExpect(jsonPath("$.totalByCategory.Food").value(30.50))
                .andExpect(jsonPath("$.totalByCategory.Transport").value(10.00));
    }
}
