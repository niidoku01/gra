package com.gra.udtms.service;

import com.gra.udtms.dto.TaxFilingDTO;
import com.gra.udtms.dto.TaxFilingResponseDTO;
import com.gra.udtms.entity.TaxFiling;
import com.gra.udtms.entity.Taxpayer;
import com.gra.udtms.repository.TaxFilingRepository;
import com.gra.udtms.repository.TaxpayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TaxFilingService {
    
    @Autowired
    private TaxFilingRepository taxFilingRepository;
    
    @Autowired
    private TaxpayerRepository taxpayerRepository;
    
    @Transactional
    public TaxFilingResponseDTO createTaxFiling(TaxFilingDTO dto) {
        Taxpayer taxpayer = taxpayerRepository.findById(dto.getTaxpayerId())
                .orElseThrow(() -> new RuntimeException("Taxpayer not found"));
        
        TaxFiling filing = new TaxFiling();
        filing.setFilingNumber(generateFilingNumber());
        filing.setTaxpayer(taxpayer);
        filing.setTaxType(TaxFiling.TaxType.valueOf(dto.getTaxType()));
        filing.setTaxPeriod(dto.getTaxPeriod());
        filing.setDueDate(dto.getDueDate());
        filing.setGrossIncome(dto.getGrossIncome());
        filing.setDeductions(dto.getDeductions());
        filing.setTaxableIncome(dto.getTaxableIncome());
        filing.setTaxAmount(dto.getTaxAmount());
        filing.setStatus(TaxFiling.FilingStatus.DRAFT);
        filing.setIsAmended(false);
        filing.setNotes(dto.getNotes());
        
        TaxFiling saved = taxFilingRepository.save(filing);
        return convertToDTO(saved);
    }
    
    @Transactional
    public TaxFilingResponseDTO submitTaxFiling(Long id) {
        TaxFiling filing = taxFilingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tax filing not found"));
        
        filing.setStatus(TaxFiling.FilingStatus.SUBMITTED);
        filing.setFilingDate(LocalDate.now());
        
        TaxFiling updated = taxFilingRepository.save(filing);
        return convertToDTO(updated);
    }
    
    public TaxFilingResponseDTO getTaxFilingById(Long id) {
        TaxFiling filing = taxFilingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tax filing not found"));
        return convertToDTO(filing);
    }
    
    public List<TaxFilingResponseDTO> getTaxFilingsByTaxpayer(Long taxpayerId) {
        return taxFilingRepository.findByTaxpayerId(taxpayerId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TaxFilingResponseDTO> getTaxFilingsByStatus(String status) {
        TaxFiling.FilingStatus filingStatus = TaxFiling.FilingStatus.valueOf(status);
        return taxFilingRepository.findByStatus(filingStatus).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TaxFilingResponseDTO> getOverdueFilings() {
        LocalDate today = LocalDate.now();
        return taxFilingRepository.findByDueDateBefore(today).stream()
                .filter(f -> f.getStatus() != TaxFiling.FilingStatus.APPROVED)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public TaxFilingResponseDTO updateFilingStatus(Long id, String status) {
        TaxFiling filing = taxFilingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tax filing not found"));
        
        filing.setStatus(TaxFiling.FilingStatus.valueOf(status));
        TaxFiling updated = taxFilingRepository.save(filing);
        return convertToDTO(updated);
    }
    
    private String generateFilingNumber() {
        return "TF-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    private TaxFilingResponseDTO convertToDTO(TaxFiling filing) {
        TaxFilingResponseDTO dto = new TaxFilingResponseDTO();
        dto.setId(filing.getId());
        dto.setFilingNumber(filing.getFilingNumber());
        dto.setTaxpayerId(filing.getTaxpayer().getId());
        dto.setTaxpayerName(filing.getTaxpayer().getBusinessName() != null ? 
            filing.getTaxpayer().getBusinessName() : filing.getTaxpayer().getUser().getFullName());
        dto.setTaxType(filing.getTaxType().name());
        dto.setTaxPeriod(filing.getTaxPeriod());
        dto.setFilingDate(filing.getFilingDate());
        dto.setDueDate(filing.getDueDate());
        dto.setGrossIncome(filing.getGrossIncome());
        dto.setDeductions(filing.getDeductions());
        dto.setTaxableIncome(filing.getTaxableIncome());
        dto.setTaxAmount(filing.getTaxAmount());
        dto.setStatus(filing.getStatus().name());
        dto.setIsAmended(filing.getIsAmended());
        dto.setNotes(filing.getNotes());
        dto.setCreatedAt(filing.getCreatedAt());
        dto.setUpdatedAt(filing.getUpdatedAt());
        return dto;
    }
}
