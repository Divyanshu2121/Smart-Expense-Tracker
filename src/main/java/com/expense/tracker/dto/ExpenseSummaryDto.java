package com.expense.tracker.dto;

import java.math.BigDecimal;
import java.util.Map;

public class ExpenseSummaryDto {

    private BigDecimal totalAmount;
    private Map<String, BigDecimal> totalByCategory;

    public ExpenseSummaryDto() {
    }

    public ExpenseSummaryDto(BigDecimal totalAmount, Map<String, BigDecimal> totalByCategory) {
        this.totalAmount = totalAmount;
        this.totalByCategory = totalByCategory;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Map<String, BigDecimal> getTotalByCategory() {
        return totalByCategory;
    }

    public void setTotalByCategory(Map<String, BigDecimal> totalByCategory) {
        this.totalByCategory = totalByCategory;
    }
}
