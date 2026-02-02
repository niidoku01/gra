package com.gra.udtms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class ComplianceRecord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "taxpayer_id", nullable = false)
    private Taxpayer taxpayer;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "compliance_type")
    private ComplianceType complianceType;
    
    @Column(name = "check_date")
    private LocalDate checkDate;
    
    @Enumerated(EnumType.STRING)
    private ComplianceStatus status;
    
    @Column(name = "score")
    private Integer score; // 0-100
    
    @Column(columnDefinition = "TEXT")
    private String findings;
    
    @Column(columnDefinition = "TEXT")
    private String recommendations;
    
    @Column(name = "next_review_date")
    private LocalDate nextReviewDate;
    
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    public enum ComplianceType {
        FILING_COMPLIANCE,
        PAYMENT_COMPLIANCE,
        DOCUMENTATION_COMPLIANCE,
        TAX_AUDIT,
        ROUTINE_CHECK
    }
    
    public enum ComplianceStatus {
        COMPLIANT,
        NON_COMPLIANT,
        PARTIALLY_COMPLIANT,
        UNDER_INVESTIGATION,
        RESOLVED
    }
}
