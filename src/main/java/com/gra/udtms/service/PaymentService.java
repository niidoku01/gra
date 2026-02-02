package com.gra.udtms.service;

import com.gra.udtms.dto.PaymentDTO;
import com.gra.udtms.dto.PaymentResponseDTO;
import com.gra.udtms.entity.Payment;
import com.gra.udtms.entity.TaxFiling;
import com.gra.udtms.entity.Taxpayer;
import com.gra.udtms.repository.PaymentRepository;
import com.gra.udtms.repository.TaxFilingRepository;
import com.gra.udtms.repository.TaxpayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PaymentService {
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    @Autowired
    private TaxpayerRepository taxpayerRepository;
    
    @Autowired
    private TaxFilingRepository taxFilingRepository;
    
    @Transactional
    public PaymentResponseDTO createPayment(PaymentDTO dto) {
        Taxpayer taxpayer = taxpayerRepository.findById(dto.getTaxpayerId())
                .orElseThrow(() -> new RuntimeException("Taxpayer not found"));
        
        Payment payment = new Payment();
        payment.setPaymentReference(generatePaymentReference());
        payment.setTaxpayer(taxpayer);
        
        if (dto.getTaxFilingId() != null) {
            TaxFiling taxFiling = taxFilingRepository.findById(dto.getTaxFilingId())
                    .orElseThrow(() -> new RuntimeException("Tax filing not found"));
            payment.setTaxFiling(taxFiling);
        }
        
        payment.setAmount(dto.getAmount());
        payment.setPaymentMethod(Payment.PaymentMethod.valueOf(dto.getPaymentMethod()));
        payment.setPaymentStatus(Payment.PaymentStatus.PENDING);
        payment.setDescription(dto.getDescription());
        
        Payment saved = paymentRepository.save(payment);
        return convertToDTO(saved);
    }
    
    @Transactional
    public PaymentResponseDTO processPayment(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        
        // Simulate payment processing
        payment.setPaymentStatus(Payment.PaymentStatus.PROCESSING);
        paymentRepository.save(payment);
        
        // In real implementation, integrate with payment gateway
        payment.setPaymentStatus(Payment.PaymentStatus.COMPLETED);
        payment.setPaymentDate(LocalDateTime.now());
        payment.setTransactionId(generateTransactionId());
        
        Payment updated = paymentRepository.save(payment);
        return convertToDTO(updated);
    }
    
    public PaymentResponseDTO getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        return convertToDTO(payment);
    }
    
    public List<PaymentResponseDTO> getPaymentsByTaxpayer(Long taxpayerId) {
        return paymentRepository.findByTaxpayerId(taxpayerId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<PaymentResponseDTO> getPaymentsByStatus(String status) {
        Payment.PaymentStatus paymentStatus = Payment.PaymentStatus.valueOf(status);
        return paymentRepository.findByPaymentStatus(paymentStatus).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public BigDecimal getTotalPaymentsByTaxpayer(Long taxpayerId) {
        return paymentRepository.getTotalPaymentsByTaxpayer(taxpayerId);
    }
    
    private String generatePaymentReference() {
        return "PAY-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    private String generateTransactionId() {
        return "TXN-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();
    }
    
    private PaymentResponseDTO convertToDTO(Payment payment) {
        PaymentResponseDTO dto = new PaymentResponseDTO();
        dto.setId(payment.getId());
        dto.setPaymentReference(payment.getPaymentReference());
        dto.setTaxpayerId(payment.getTaxpayer().getId());
        dto.setTaxFilingId(payment.getTaxFiling() != null ? payment.getTaxFiling().getId() : null);
        dto.setAmount(payment.getAmount());
        dto.setPaymentMethod(payment.getPaymentMethod().name());
        dto.setPaymentStatus(payment.getPaymentStatus().name());
        dto.setTransactionId(payment.getTransactionId());
        dto.setPaymentDate(payment.getPaymentDate());
        dto.setDescription(payment.getDescription());
        dto.setCreatedAt(payment.getCreatedAt());
        return dto;
    }
}
