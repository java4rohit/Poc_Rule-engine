package com.vendor.rules.dto;

import com.vendor.rules.model.Rule;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Response DTO for vendor evaluation results.
 * Contains the classification result and supporting information.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VendorEvaluationResponse {
    
    /**
     * Unique evaluation ID for reference
     */
    private String evaluationId;
    
    /**
     * Vendor identifier
     */
    private String vendorId;
    
    /**
     * Vendor name
     */
    private String vendorName;
    
    /**
     * Final classification result
     */
    private Rule.VendorClassification classification;
    
    /**
     * Human-readable reason for classification
     */
    private String classificationReason;
    
    /**
     * Statistics about the evaluation
     */
    private EvaluationStatistics statistics;
    
    /**
     * Details about the rule that was applied
     */
    private AppliedRuleInfo appliedRule;
    
    /**
     * Timestamp of evaluation
     */
    private LocalDateTime evaluatedAt;
    
    /**
     * Success/failure status
     */
    private boolean success;
    
    /**
     * Error message if evaluation failed
     */
    private String errorMessage;
    
    /**
     * Inner class for evaluation statistics
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EvaluationStatistics {
        private int totalQuestions;
        private int yesCount;
        private int noCount;
        private double yesPercentage;
        private Map<String, String> answers;
    }
    
    /**
     * Inner class for applied rule information
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AppliedRuleInfo {
        private String ruleId;
        private String ruleName;
        private String ruleDescription;
        private Double thresholdValue;
        private String operator;
    }
}
