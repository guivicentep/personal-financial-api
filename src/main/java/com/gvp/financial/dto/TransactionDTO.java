package com.gvp.financial.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDTO {
    private LocalDate date;
    private BigDecimal value;
    private Boolean incomeOutcome;
    private Long categoryId;
    private String description;
}
