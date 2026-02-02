package com.gra.udtms.service;

import com.gra.udtms.dto.TaxpayerRegistrationDTO;
import com.gra.udtms.dto.TaxpayerResponseDTO;
import com.gra.udtms.entity.Taxpayer;
import com.gra.udtms.entity.User;
import com.gra.udtms.repository.TaxpayerRepository;
import com.gra.udtms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaxpayerService {
    
    @Autowired
    private TaxpayerRepository taxpayerRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Transactional
    public TaxpayerResponseDTO registerTaxpayer(TaxpayerRegistrationDTO dto) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (taxpayerRepository.existsByTin(dto.getTin())) {
            throw new RuntimeException("TIN already registered");
        }
        
        Taxpayer taxpayer = new Taxpayer();
        taxpayer.setTin(dto.getTin());
        taxpayer.setBusinessName(dto.getBusinessName());
        taxpayer.setBusinessType(dto.getBusinessType());
        taxpayer.setRegistrationNumber(dto.getRegistrationNumber());
        taxpayer.setAddress(dto.getAddress());
        taxpayer.setCity(dto.getCity());
        taxpayer.setRegion(dto.getRegion());
        taxpayer.setPostalCode(dto.getPostalCode());
        taxpayer.setTaxpayerType(Taxpayer.TaxpayerType.valueOf(dto.getTaxpayerType()));
        taxpayer.setVerificationStatus(Taxpayer.VerificationStatus.PENDING);
        taxpayer.setUser(user);
        
        Taxpayer saved = taxpayerRepository.save(taxpayer);
        return convertToDTO(saved);
    }
    
    public TaxpayerResponseDTO getTaxpayerById(Long id) {
        Taxpayer taxpayer = taxpayerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Taxpayer not found"));
        return convertToDTO(taxpayer);
    }
    
    public TaxpayerResponseDTO getTaxpayerByTin(String tin) {
        Taxpayer taxpayer = taxpayerRepository.findByTin(tin)
                .orElseThrow(() -> new RuntimeException("Taxpayer not found with TIN: " + tin));
        return convertToDTO(taxpayer);
    }
    
    public TaxpayerResponseDTO getCurrentTaxpayer() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Taxpayer taxpayer = taxpayerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Taxpayer profile not found"));
        
        return convertToDTO(taxpayer);
    }
    
    public List<TaxpayerResponseDTO> getAllTaxpayers() {
        return taxpayerRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public TaxpayerResponseDTO updateVerificationStatus(Long id, String status) {
        Taxpayer taxpayer = taxpayerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Taxpayer not found"));
        
        taxpayer.setVerificationStatus(Taxpayer.VerificationStatus.valueOf(status));
        Taxpayer updated = taxpayerRepository.save(taxpayer);
        return convertToDTO(updated);
    }
    
    private TaxpayerResponseDTO convertToDTO(Taxpayer taxpayer) {
        TaxpayerResponseDTO dto = new TaxpayerResponseDTO();
        dto.setId(taxpayer.getId());
        dto.setTin(taxpayer.getTin());
        dto.setBusinessName(taxpayer.getBusinessName());
        dto.setBusinessType(taxpayer.getBusinessType());
        dto.setRegistrationNumber(taxpayer.getRegistrationNumber());
        dto.setAddress(taxpayer.getAddress());
        dto.setCity(taxpayer.getCity());
        dto.setRegion(taxpayer.getRegion());
        dto.setPostalCode(taxpayer.getPostalCode());
        dto.setVerificationStatus(taxpayer.getVerificationStatus().name());
        dto.setTaxpayerType(taxpayer.getTaxpayerType().name());
        dto.setCreatedAt(taxpayer.getCreatedAt());
        dto.setUpdatedAt(taxpayer.getUpdatedAt());
        return dto;
    }
}
