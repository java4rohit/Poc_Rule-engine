package com.vendor.rules.dto;

import com.vendor.rules.model.Rule;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Data Transfer Object for Rule entity.
 * Used to transfer rule data between frontend and backend.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RuleDTO {
    
    private String id;
    
    @NotBlank(message = "Rule name is required")
    private String ruleName;
    
    private String description;
    
    @NotNull(message = "Rule type is required")
    private Rule.RuleType ruleType;
    
    @NotBlank(message = "Evaluation field is required")
    private String evaluationField;
    
    @NotNull(message = "Operator is required")
    private Rule.ComparisonOperator operator;
    
    @NotNull(message = "Threshold value is required")
    private Double thresholdValue;
    
    @NotNull(message = "Result if true is required")
    private Rule.VendorClassification resultIfTrue;
    
    private Rule.VendorClassification resultIfFalse;
    
    private int priority;
    
    private boolean active;
    
    /**
     * Convert DTO to Entity
     */
    public Rule toEntity() {
        return Rule.builder()
                .id(this.id)
                .ruleName(this.ruleName)
                .description(this.description)
                .ruleType(this.ruleType)
                .evaluationField(this.evaluationField)
                .operator(this.operator)
                .thresholdValue(this.thresholdValue)
                .resultIfTrue(this.resultIfTrue)
                .resultIfFalse(this.resultIfFalse)
                .priority(this.priority)
                .active(this.active)
                .build();
    }
    
    /**
     * Create DTO from Entity
     */
    public static RuleDTO fromEntity(Rule rule) {
        return RuleDTO.builder()
                .id(rule.getId())
                .ruleName(rule.getRuleName())
                .description(rule.getDescription())
                .ruleType(rule.getRuleType())
                .evaluationField(rule.getEvaluationField())
                .operator(rule.getOperator())
                .thresholdValue(rule.getThresholdValue())
                .resultIfTrue(rule.getResultIfTrue())
                .resultIfFalse(rule.getResultIfFalse())
                .priority(rule.getPriority())
                .active(rule.isActive())
                .build();
    }
}
