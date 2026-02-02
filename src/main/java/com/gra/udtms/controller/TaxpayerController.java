package com.gra.udtms.controller;

import com.gra.udtms.dto.ApiResponse;
import com.gra.udtms.dto.TaxpayerRegistrationDTO;
import com.gra.udtms.dto.TaxpayerResponseDTO;
import com.gra.udtms.service.TaxpayerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/taxpayer")
@Tag(name = "Taxpayer", description = "Taxpayer registration and management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
@CrossOrigin(origins = "*", maxAge = 3600)
public class TaxpayerController {
    
    @Autowired
    private TaxpayerService taxpayerService;
    
    @PostMapping("/register")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'ADMIN')")
    @Operation(summary = "Register taxpayer profile")
    public ResponseEntity<ApiResponse<TaxpayerResponseDTO>> registerTaxpayer(
            @Valid @RequestBody TaxpayerRegistrationDTO dto) {
        try {
            TaxpayerResponseDTO response = taxpayerService.registerTaxpayer(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Taxpayer registered successfully", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/profile")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'ADMIN')")
    @Operation(summary = "Get current taxpayer profile")
    public ResponseEntity<ApiResponse<TaxpayerResponseDTO>> getCurrentTaxpayer() {
        try {
            TaxpayerResponseDTO response = taxpayerService.getCurrentTaxpayer();
            return ResponseEntity.ok(ApiResponse.success("Taxpayer profile retrieved", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get taxpayer by ID")
    public ResponseEntity<ApiResponse<TaxpayerResponseDTO>> getTaxpayerById(@PathVariable Long id) {
        try {
            TaxpayerResponseDTO response = taxpayerService.getTaxpayerById(id);
            return ResponseEntity.ok(ApiResponse.success("Taxpayer found", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/tin/{tin}")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get taxpayer by TIN")
    public ResponseEntity<ApiResponse<TaxpayerResponseDTO>> getTaxpayerByTin(@PathVariable String tin) {
        try {
            TaxpayerResponseDTO response = taxpayerService.getTaxpayerByTin(tin);
            return ResponseEntity.ok(ApiResponse.success("Taxpayer found", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get all taxpayers")
    public ResponseEntity<ApiResponse<List<TaxpayerResponseDTO>>> getAllTaxpayers() {
        List<TaxpayerResponseDTO> taxpayers = taxpayerService.getAllTaxpayers();
        return ResponseEntity.ok(ApiResponse.success("Taxpayers retrieved", taxpayers));
    }
    
    @PutMapping("/{id}/verification-status")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Update taxpayer verification status")
    public ResponseEntity<ApiResponse<TaxpayerResponseDTO>> updateVerificationStatus(
            @PathVariable Long id, @RequestParam String status) {
        try {
            TaxpayerResponseDTO response = taxpayerService.updateVerificationStatus(id, status);
            return ResponseEntity.ok(ApiResponse.success("Verification status updated", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}
