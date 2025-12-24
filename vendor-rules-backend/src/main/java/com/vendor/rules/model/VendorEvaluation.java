package com.vendor.rules.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * VendorEvaluation entity storing the results of vendor classification evaluations.
 * Maintains audit trail of all evaluations performed.
 */
@Document(collection = "vendor_evaluations")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VendorEvaluation {
    
    @Id
    private String id;
    
    /**
     * Vendor identifier (could be name, ID, etc.)
     */
    private String vendorId;
    
    /**
     * Vendor name for display purposes
     */
    private String vendorName;
    
    /**
     * Map of question IDs to answers provided
     * Key: Question ID, Value: Answer (YES/NO)
     */
    private Map<String, String> answers;
    
    /**
     * Count of YES answers
     */
    private int yesCount;
    
    /**
     * Count of NO answers
     */
    private int noCount;
    
    /**
     * Total questions answered
     */
    private int totalQuestions;
    
    /**
     * Final classification result
     */
    private Rule.VendorClassification classification;
    
    /**
     * Rule that was applied for this classification
     */
    private String appliedRuleId;
    
    /**
     * Name of the rule applied
     */
    private String appliedRuleName;
    
    /**
     * Explanation of why this classification was given
     */
    private String classificationReason;
    
    /**
     * Timestamp when evaluation was performed
     */
    private LocalDateTime evaluatedAt;
    
    /**
     * User who performed the evaluation
     */
    private String evaluatedBy;
    
    /**
     * Additional metadata for tracking
     */
    private Map<String, Object> metadata;
    
    /**
     * Status of the evaluation
     */
    private EvaluationStatus status;
    
    /**
     * Enum for evaluation status
     */
    public enum EvaluationStatus {
        COMPLETED,
        PENDING,
        FAILED
    }
}
