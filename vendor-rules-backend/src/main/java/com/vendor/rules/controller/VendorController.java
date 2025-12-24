package com.vendor.rules.controller;

import com.vendor.rules.dto.VendorEvaluationRequest;
import com.vendor.rules.dto.VendorEvaluationResponse;
import com.vendor.rules.model.VendorEvaluation;
import com.vendor.rules.service.VendorEvaluationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * REST Controller for vendor evaluation operations.
 * Provides endpoints for vendor classification and history.
 */
@RestController
@RequestMapping("/api/vendor")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Configure appropriately for production
@Slf4j
public class VendorController {
    
    private final VendorEvaluationService vendorEvaluationService;
    
    /**
     * Evaluate a vendor based on their answers to questions
     * This is the main endpoint for vendor classification
     * 
     * @param request The evaluation request containing vendor info and answers
     * @return The evaluation response with classification result
     */
    @PostMapping("/evaluate")
    public ResponseEntity<VendorEvaluationResponse> evaluateVendor(
            @Valid @RequestBody VendorEvaluationRequest request) {
        
        log.info("Received vendor evaluation request for: {} ({})", 
                request.getVendorName(), request.getVendorId());
        
        VendorEvaluationResponse response = vendorEvaluationService.evaluateVendor(request);
        
        if (response.isSuccess()) {
            log.info("Vendor {} classified as: {}", 
                    request.getVendorId(), response.getClassification());
            return ResponseEntity.ok(response);
        } else {
            log.error("Vendor evaluation failed: {}", response.getErrorMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    
    /**
     * Get evaluation history for a specific vendor
     * 
     * @param vendorId The vendor ID
     * @return List of past evaluations for the vendor
     */
    @GetMapping("/{vendorId}/history")
    public ResponseEntity<List<VendorEvaluation>> getVendorHistory(@PathVariable String vendorId) {
        log.info("Fetching evaluation history for vendor: {}", vendorId);
        List<VendorEvaluation> history = vendorEvaluationService.getVendorHistory(vendorId);
        return ResponseEntity.ok(history);
    }
    
    /**
     * Get the latest evaluation for a specific vendor
     * 
     * @param vendorId The vendor ID
     * @return Latest evaluation or 404 if no evaluations exist
     */
    @GetMapping("/{vendorId}/latest")
    public ResponseEntity<VendorEvaluation> getLatestEvaluation(@PathVariable String vendorId) {
        log.info("Fetching latest evaluation for vendor: {}", vendorId);
        VendorEvaluation evaluation = vendorEvaluationService.getLatestEvaluation(vendorId);
        
        if (evaluation != null) {
            return ResponseEntity.ok(evaluation);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
