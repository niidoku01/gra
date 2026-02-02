package com.gra.udtms.repository;

import com.gra.udtms.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByPaymentReference(String paymentReference);
    List<Payment> findByTaxpayerId(Long taxpayerId);
    List<Payment> findByPaymentStatus(Payment.PaymentStatus status);
    List<Payment> findByTaxFilingId(Long taxFilingId);
    
    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.taxpayer.id = :taxpayerId AND p.paymentStatus = 'COMPLETED'")
    BigDecimal getTotalPaymentsByTaxpayer(Long taxpayerId);
}
