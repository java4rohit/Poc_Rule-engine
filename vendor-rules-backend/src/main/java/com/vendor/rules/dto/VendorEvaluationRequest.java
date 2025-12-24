package com.vendor.rules.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Map;

/**
 * Request DTO for vendor evaluation.
 * Contains vendor information and their answers to questions.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VendorEvaluationRequest {
    
    @NotBlank(message = "Vendor ID is required")
    private String vendorId;
    
    @NotBlank(message = "Vendor name is required")
    private String vendorName;
    
    /**
     * Map of question IDs to answers
     * Key: Question ID, Value: Answer (YES/NO)
     */
    @NotNull(message = "Answers are required")
    private Map<String, String> answers;
    
    /**
     * Optional: User performing the evaluation
     */
    private String evaluatedBy;
    
    /**
     * Optional: Additional metadata
     */
    private Map<String, Object> metadata;
}
