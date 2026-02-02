package com.gra.udtms.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaxFilingDTO {
    
    @NotNull(message = "Taxpayer ID is required")
    private Long taxpayerId;
    
    @NotBlank(message = "Tax type is required")
    private String taxType;
    
    @NotBlank(message = "Tax period is required")
    private String taxPeriod;
    
    @NotNull(message = "Due date is required")
    private LocalDate dueDate;
    
    @NotNull(message = "Gross income is required")
    @DecimalMin(value = "0.0", message = "Gross income must be positive")
    private BigDecimal grossIncome;
    
    @NotNull(message = "Deductions are required")
    @DecimalMin(value = "0.0", message = "Deductions must be positive")
    private BigDecimal deductions;
    
    @NotNull(message = "Taxable income is required")
    @DecimalMin(value = "0.0", message = "Taxable income must be positive")
    private BigDecimal taxableIncome;
    
    @NotNull(message = "Tax amount is required")
    @DecimalMin(value = "0.0", message = "Tax amount must be positive")
    private BigDecimal taxAmount;
    
    private String notes;
}
