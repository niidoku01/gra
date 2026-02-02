package com.gra.udtms.repository;

import com.gra.udtms.entity.TaxFiling;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TaxFilingRepository extends JpaRepository<TaxFiling, Long> {
    Optional<TaxFiling> findByFilingNumber(String filingNumber);
    List<TaxFiling> findByTaxpayerId(Long taxpayerId);
    List<TaxFiling> findByStatus(TaxFiling.FilingStatus status);
    List<TaxFiling> findByTaxpayerIdAndStatus(Long taxpayerId, TaxFiling.FilingStatus status);
    List<TaxFiling> findByDueDateBefore(LocalDate date);
    
    @Query("SELECT f FROM TaxFiling f WHERE f.taxpayer.id = :taxpayerId AND f.taxType = :taxType")
    List<TaxFiling> findByTaxpayerIdAndTaxType(Long taxpayerId, TaxFiling.TaxType taxType);
}
