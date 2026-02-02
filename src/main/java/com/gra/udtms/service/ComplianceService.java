package com.gra.udtms.service;

import com.gra.udtms.entity.ComplianceRecord;
import com.gra.udtms.entity.Taxpayer;
import com.gra.udtms.repository.ComplianceRecordRepository;
import com.gra.udtms.repository.TaxpayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ComplianceService {
    
    @Autowired
    private ComplianceRecordRepository complianceRecordRepository;
    
    @Autowired
    private TaxpayerRepository taxpayerRepository;
    
    @Transactional
    public ComplianceRecord performComplianceCheck(Long taxpayerId, ComplianceRecord.ComplianceType type) {
        Taxpayer taxpayer = taxpayerRepository.findById(taxpayerId)
                .orElseThrow(() -> new RuntimeException("Taxpayer not found"));
        
        ComplianceRecord record = new ComplianceRecord();
        record.setTaxpayer(taxpayer);
        record.setComplianceType(type);
        record.setCheckDate(LocalDate.now());
        
        // Perform compliance logic here
        int score = calculateComplianceScore(taxpayer, type);
        record.setScore(score);
        
        if (score >= 80) {
            record.setStatus(ComplianceRecord.ComplianceStatus.COMPLIANT);
            record.setFindings("Taxpayer is fully compliant");
        } else if (score >= 50) {
            record.setStatus(ComplianceRecord.ComplianceStatus.PARTIALLY_COMPLIANT);
            record.setFindings("Taxpayer has minor compliance issues");
        } else {
            record.setStatus(ComplianceRecord.ComplianceStatus.NON_COMPLIANT);
            record.setFindings("Taxpayer has significant compliance issues");
        }
        
        record.setNextReviewDate(LocalDate.now().plusMonths(3));
        
        return complianceRecordRepository.save(record);
    }
    
    public List<ComplianceRecord> getComplianceRecordsByTaxpayer(Long taxpayerId) {
        return complianceRecordRepository.findByTaxpayerId(taxpayerId);
    }
    
    public List<ComplianceRecord> getNonCompliantRecords() {
        return complianceRecordRepository.findByStatus(ComplianceRecord.ComplianceStatus.NON_COMPLIANT);
    }
    
    private int calculateComplianceScore(Taxpayer taxpayer, ComplianceRecord.ComplianceType type) {
        // Simplified compliance scoring logic
        // In real implementation, this would be more complex
        int baseScore = 70;
        
        if (taxpayer.getVerificationStatus() == Taxpayer.VerificationStatus.VERIFIED) {
            baseScore += 10;
        }
        
        // Additional scoring logic based on filing history, payment history, etc.
        
        return Math.min(100, baseScore);
    }
}
