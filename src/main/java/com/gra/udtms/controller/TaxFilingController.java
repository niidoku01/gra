package com.gra.udtms.controller;

import com.gra.udtms.dto.ApiResponse;
import com.gra.udtms.dto.TaxFilingDTO;
import com.gra.udtms.dto.TaxFilingResponseDTO;
import com.gra.udtms.service.TaxFilingService;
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
@RequestMapping("/api/filing")
@Tag(name = "Tax Filing", description = "Electronic tax filing endpoints")
@SecurityRequirement(name = "Bearer Authentication")
@CrossOrigin(origins = "*", maxAge = 3600)
public class TaxFilingController {
    
    @Autowired
    private TaxFilingService taxFilingService;
    
    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'ADMIN')")
    @Operation(summary = "Create a new tax filing")
    public ResponseEntity<ApiResponse<TaxFilingResponseDTO>> createTaxFiling(
            @Valid @RequestBody TaxFilingDTO dto) {
        try {
            TaxFilingResponseDTO response = taxFilingService.createTaxFiling(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Tax filing created successfully", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PostMapping("/{id}/submit")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'ADMIN')")
    @Operation(summary = "Submit a tax filing")
    public ResponseEntity<ApiResponse<TaxFilingResponseDTO>> submitTaxFiling(@PathVariable Long id) {
        try {
            TaxFilingResponseDTO response = taxFilingService.submitTaxFiling(id);
            return ResponseEntity.ok(ApiResponse.success("Tax filing submitted successfully", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get tax filing by ID")
    public ResponseEntity<ApiResponse<TaxFilingResponseDTO>> getTaxFilingById(@PathVariable Long id) {
        try {
            TaxFilingResponseDTO response = taxFilingService.getTaxFilingById(id);
            return ResponseEntity.ok(ApiResponse.success("Tax filing found", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/taxpayer/{taxpayerId}")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get all tax filings for a taxpayer")
    public ResponseEntity<ApiResponse<List<TaxFilingResponseDTO>>> getTaxFilingsByTaxpayer(
            @PathVariable Long taxpayerId) {
        List<TaxFilingResponseDTO> filings = taxFilingService.getTaxFilingsByTaxpayer(taxpayerId);
        return ResponseEntity.ok(ApiResponse.success("Tax filings retrieved", filings));
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get tax filings by status")
    public ResponseEntity<ApiResponse<List<TaxFilingResponseDTO>>> getTaxFilingsByStatus(
            @PathVariable String status) {
        try {
            List<TaxFilingResponseDTO> filings = taxFilingService.getTaxFilingsByStatus(status);
            return ResponseEntity.ok(ApiResponse.success("Tax filings retrieved", filings));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/overdue")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get overdue tax filings")
    public ResponseEntity<ApiResponse<List<TaxFilingResponseDTO>>> getOverdueFilings() {
        List<TaxFilingResponseDTO> filings = taxFilingService.getOverdueFilings();
        return ResponseEntity.ok(ApiResponse.success("Overdue filings retrieved", filings));
    }
    
    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Update tax filing status")
    public ResponseEntity<ApiResponse<TaxFilingResponseDTO>> updateFilingStatus(
            @PathVariable Long id, @RequestParam String status) {
        try {
            TaxFilingResponseDTO response = taxFilingService.updateFilingStatus(id, status);
            return ResponseEntity.ok(ApiResponse.success("Filing status updated", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}
