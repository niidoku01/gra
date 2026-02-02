package com.gra.udtms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tax_filings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class TaxFiling {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false, name = "filing_number")
    private String filingNumber;
    
    @ManyToOne
    @JoinColumn(name = "taxpayer_id", nullable = false)
    private Taxpayer taxpayer;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "tax_type", nullable = false)
    private TaxType taxType;
    
    @Column(name = "tax_period")
    private String taxPeriod; // e.g., "2025-Q1" or "2025"
    
    @Column(name = "filing_date")
    private LocalDate filingDate;
    
    @Column(name = "due_date")
    private LocalDate dueDate;
    
    @Column(name = "gross_income", precision = 15, scale = 2)
    private BigDecimal grossIncome;
    
    @Column(name = "deductions", precision = 15, scale = 2)
    private BigDecimal deductions;
    
    @Column(name = "taxable_income", precision = 15, scale = 2)
    private BigDecimal taxableIncome;
    
    @Column(name = "tax_amount", precision = 15, scale = 2)
    private BigDecimal taxAmount;
    
    @Enumerated(EnumType.STRING)
    private FilingStatus status = FilingStatus.DRAFT;
    
    @Column(name = "is_amended")
    private Boolean isAmended = false;
    
    @Column(name = "amended_filing_id")
    private Long amendedFilingId;
    
    @Column(columnDefinition = "TEXT")
    private String notes;
    
    @OneToMany(mappedBy = "taxFiling", cascade = CascadeType.ALL)
    private List<Payment> payments;
    
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    public enum TaxType {
        INCOME_TAX,
        VAT,
        CORPORATE_TAX,
        WITHHOLDING_TAX,
        PROPERTY_TAX,
        EXCISE_TAX,
        CUSTOMS_DUTY
    }
    
    public enum FilingStatus {
        DRAFT,
        SUBMITTED,
        UNDER_REVIEW,
        APPROVED,
        REJECTED,
        AMENDED
    }
}
