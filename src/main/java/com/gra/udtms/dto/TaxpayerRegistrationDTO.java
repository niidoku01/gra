package com.gra.udtms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaxpayerRegistrationDTO {
    
    @NotBlank(message = "TIN is required")
    private String tin;
    
    private String businessName;
    
    private String businessType;
    
    private String registrationNumber;
    
    @NotBlank(message = "Address is required")
    private String address;
    
    private String city;
    
    private String region;
    
    private String postalCode;
    
    @NotNull(message = "Taxpayer type is required")
    private String taxpayerType; // INDIVIDUAL, SOLE_PROPRIETOR, etc.
}
