package com.gra.udtms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "taxpayers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Taxpayer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false, name = "tin")
    private String tin; // Tax Identification Number
    
    @Column(name = "business_name")
    private String businessName;
    
    @Column(name = "business_type")
    private String businessType;
    
    @Column(name = "registration_number")
    private String registrationNumber;
    
    private String address;
    
    private String city;
    
    private String region;
    
    @Column(name = "postal_code")
    private String postalCode;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status")
    private VerificationStatus verificationStatus = VerificationStatus.PENDING;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "taxpayer_type")
    private TaxpayerType taxpayerType;
    
    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;
    
    @OneToMany(mappedBy = "taxpayer", cascade = CascadeType.ALL)
    private List<TaxFiling> taxFilings;
    
    @OneToMany(mappedBy = "taxpayer", cascade = CascadeType.ALL)
    private List<Payment> payments;
    
    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    public enum VerificationStatus {
        PENDING,
        VERIFIED,
        REJECTED,
        UNDER_REVIEW
    }
    
    public enum TaxpayerType {
        INDIVIDUAL,
        SOLE_PROPRIETOR,
        PARTNERSHIP,
        CORPORATION,
        NON_PROFIT
    }
}
