package com.gra.udtms.repository;

import com.gra.udtms.entity.ComplianceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ComplianceRecordRepository extends JpaRepository<ComplianceRecord, Long> {
    List<ComplianceRecord> findByTaxpayerId(Long taxpayerId);
    List<ComplianceRecord> findByStatus(ComplianceRecord.ComplianceStatus status);
    List<ComplianceRecord> findByComplianceType(ComplianceRecord.ComplianceType type);
}
