package com.gra.udtms.controller;

import com.gra.udtms.dto.ApiResponse;
import com.gra.udtms.entity.ComplianceRecord;
import com.gra.udtms.service.ComplianceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliance")
@Tag(name = "Compliance", description = "Compliance monitoring and audit endpoints")
@SecurityRequirement(name = "Bearer Authentication")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ComplianceController {
    
    @Autowired
    private ComplianceService complianceService;
    
    @PostMapping("/check/{taxpayerId}")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'AUDITOR', 'ADMIN')")
    @Operation(summary = "Perform compliance check on a taxpayer")
    public ResponseEntity<ApiResponse<ComplianceRecord>> performComplianceCheck(
            @PathVariable Long taxpayerId,
            @RequestParam String complianceType) {
        try {
            ComplianceRecord.ComplianceType type = ComplianceRecord.ComplianceType.valueOf(complianceType);
            ComplianceRecord record = complianceService.performComplianceCheck(taxpayerId, type);
            return ResponseEntity.ok(ApiResponse.success("Compliance check completed", record));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/taxpayer/{taxpayerId}")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'AUDITOR', 'ADMIN')")
    @Operation(summary = "Get compliance records for a taxpayer")
    public ResponseEntity<ApiResponse<List<ComplianceRecord>>> getComplianceRecordsByTaxpayer(
            @PathVariable Long taxpayerId) {
        List<ComplianceRecord> records = complianceService.getComplianceRecordsByTaxpayer(taxpayerId);
        return ResponseEntity.ok(ApiResponse.success("Compliance records retrieved", records));
    }
    
    @GetMapping("/non-compliant")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'AUDITOR', 'ADMIN')")
    @Operation(summary = "Get all non-compliant taxpayers")
    public ResponseEntity<ApiResponse<List<ComplianceRecord>>> getNonCompliantRecords() {
        List<ComplianceRecord> records = complianceService.getNonCompliantRecords();
        return ResponseEntity.ok(ApiResponse.success("Non-compliant records retrieved", records));
    }
}
