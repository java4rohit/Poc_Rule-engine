package com.vendor.rules.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * Rule entity representing business rules for vendor classification.
 * Rules can be configured without code changes.
 */
@Document(collection = "rules")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Rule {
    
    @Id
    private String id;
    
    /**
     * Name of the rule for identification
     */
    private String ruleName;
    
    /**
     * Description of what this rule does
     */
    private String description;
    
    /**
     * Type of rule (e.g., THRESHOLD, PERCENTAGE)
     */
    private RuleType ruleType;
    
    /**
     * Field to evaluate (e.g., "YES_COUNT")
     */
    private String evaluationField;
    
    /**
     * Operator for comparison (e.g., GREATER_THAN_OR_EQUAL)
     */
    private ComparisonOperator operator;
    
    /**
     * Threshold value for comparison
     */
    private Double thresholdValue;
    
    /**
     * Result when rule evaluates to true
     */
    private VendorClassification resultIfTrue;
    
    /**
     * Result when rule evaluates to false
     */
    private VendorClassification resultIfFalse;
    
    /**
     * Priority of rule execution (lower number = higher priority)
     */
    private int priority;
    
    /**
     * Flag to enable/disable rules
     */
    private boolean active;
    
    /**
     * Timestamp when rule was created
     */
    private LocalDateTime createdAt;
    
    /**
     * Timestamp when rule was last updated
     */
    private LocalDateTime updatedAt;
    
    /**
     * User who created/last updated the rule
     */
    private String updatedBy;
    
    /**
     * Enum for rule types
     */
    public enum RuleType {
        THRESHOLD,      // Simple threshold-based rules
        PERCENTAGE,     // Percentage-based rules
        COMPLEX        // For future complex rule combinations
    }
    
    /**
     * Enum for comparison operators
     */
    public enum ComparisonOperator {
        GREATER_THAN,
        GREATER_THAN_OR_EQUAL,
        LESS_THAN,
        LESS_THAN_OR_EQUAL,
        EQUAL,
        NOT_EQUAL
    }
    
    /**
     * Enum for vendor classification results
     */
    public enum VendorClassification {
        CRITICAL,
        NON_CRITICAL,
        UNDEFINED      // When no rule matches
    }
}
