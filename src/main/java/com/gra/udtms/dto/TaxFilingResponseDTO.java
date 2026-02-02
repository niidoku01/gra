package com.gra.udtms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaxFilingResponseDTO {
    private Long id;
    private String filingNumber;
    private Long taxpayerId;
    private String taxpayerName;
    private String taxType;
    private String taxPeriod;
    private LocalDate filingDate;
    private LocalDate dueDate;
    private BigDecimal grossIncome;
    private BigDecimal deductions;
    private BigDecimal taxableIncome;
    private BigDecimal taxAmount;
    private String status;
    private Boolean isAmended;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
