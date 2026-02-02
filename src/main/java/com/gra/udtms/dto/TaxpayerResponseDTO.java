package com.gra.udtms.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaxpayerResponseDTO {
    private Long id;
    private String tin;
    private String businessName;
    private String businessType;
    private String registrationNumber;
    private String address;
    private String city;
    private String region;
    private String postalCode;
    private String verificationStatus;
    private String taxpayerType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
