package com.praneeth.expensetracker.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class ExpenseDto {
    private String title;
    private String description;
    private BigDecimal amount;
    private String currency;
    private String category;
    private String paymentMethod;
    private LocalDate date;
    private LocalTime time;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long userID;
}
