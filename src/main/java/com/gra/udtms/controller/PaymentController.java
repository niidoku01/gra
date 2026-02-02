package com.gra.udtms.controller;

import com.gra.udtms.dto.ApiResponse;
import com.gra.udtms.dto.PaymentDTO;
import com.gra.udtms.dto.PaymentResponseDTO;
import com.gra.udtms.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/payment")
@Tag(name = "Payment", description = "Electronic tax payment endpoints")
@SecurityRequirement(name = "Bearer Authentication")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'ADMIN')")
    @Operation(summary = "Create a new payment")
    public ResponseEntity<ApiResponse<PaymentResponseDTO>> createPayment(
            @Valid @RequestBody PaymentDTO dto) {
        try {
            PaymentResponseDTO response = paymentService.createPayment(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Payment created successfully", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @PostMapping("/{id}/process")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'ADMIN')")
    @Operation(summary = "Process a payment")
    public ResponseEntity<ApiResponse<PaymentResponseDTO>> processPayment(@PathVariable Long id) {
        try {
            PaymentResponseDTO response = paymentService.processPayment(id);
            return ResponseEntity.ok(ApiResponse.success("Payment processed successfully", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get payment by ID")
    public ResponseEntity<ApiResponse<PaymentResponseDTO>> getPaymentById(@PathVariable Long id) {
        try {
            PaymentResponseDTO response = paymentService.getPaymentById(id);
            return ResponseEntity.ok(ApiResponse.success("Payment found", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
    
    @GetMapping("/taxpayer/{taxpayerId}")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get all payments for a taxpayer")
    public ResponseEntity<ApiResponse<List<PaymentResponseDTO>>> getPaymentsByTaxpayer(
            @PathVariable Long taxpayerId) {
        List<PaymentResponseDTO> payments = paymentService.getPaymentsByTaxpayer(taxpayerId);
        return ResponseEntity.ok(ApiResponse.success("Payments retrieved", payments));
    }
    
    @GetMapping("/taxpayer/{taxpayerId}/total")
    @PreAuthorize("hasAnyRole('TAXPAYER', 'TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get total payments for a taxpayer")
    public ResponseEntity<ApiResponse<BigDecimal>> getTotalPaymentsByTaxpayer(
            @PathVariable Long taxpayerId) {
        BigDecimal total = paymentService.getTotalPaymentsByTaxpayer(taxpayerId);
        return ResponseEntity.ok(ApiResponse.success("Total payments calculated", total));
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('TAX_OFFICER', 'ADMIN')")
    @Operation(summary = "Get payments by status")
    public ResponseEntity<ApiResponse<List<PaymentResponseDTO>>> getPaymentsByStatus(
            @PathVariable String status) {
        try {
            List<PaymentResponseDTO> payments = paymentService.getPaymentsByStatus(status);
            return ResponseEntity.ok(ApiResponse.success("Payments retrieved", payments));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}
