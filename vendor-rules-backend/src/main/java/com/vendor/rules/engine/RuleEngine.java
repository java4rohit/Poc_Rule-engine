package com.vendor.rules.engine;

import com.vendor.rules.model.Rule;
import com.vendor.rules.model.VendorEvaluation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Rule Engine for evaluating vendor classification rules.
 * This is a simple, extensible engine that can evaluate different types of rules.
 */
@Component
@Slf4j
public class RuleEngine {
    
    /**
     * Evaluate a rule against vendor evaluation data
     * 
     * @param rule The rule to evaluate
     * @param evaluation The vendor evaluation containing answers
     * @return true if rule condition is met, false otherwise
     */
    public boolean evaluateRule(Rule rule, VendorEvaluation evaluation) {
        log.debug("Evaluating rule: {} for vendor: {}", rule.getRuleName(), evaluation.getVendorId());
        
        // Get the value to evaluate based on the evaluation field
        double evaluationValue = getEvaluationValue(rule.getEvaluationField(), evaluation);
        
        // Apply the comparison operator
        boolean result = applyOperator(evaluationValue, rule.getOperator(), rule.getThresholdValue());
        
        log.debug("Rule evaluation result: {} (value: {}, operator: {}, threshold: {})", 
            result, evaluationValue, rule.getOperator(), rule.getThresholdValue());
        
        return result;
    }
    
    /**
     * Get the value to evaluate based on the field name
     * 
     * @param fieldName Name of the field to evaluate
     * @param evaluation Vendor evaluation data
     * @return The numeric value for comparison
     */
    private double getEvaluationValue(String fieldName, VendorEvaluation evaluation) {
        switch (fieldName.toUpperCase()) {
            case "YES_COUNT":
                return evaluation.getYesCount();
            
            case "NO_COUNT":
                return evaluation.getNoCount();
            
            case "YES_PERCENTAGE":
                if (evaluation.getTotalQuestions() == 0) return 0;
                return (evaluation.getYesCount() * 100.0) / evaluation.getTotalQuestions();
            
            case "NO_PERCENTAGE":
                if (evaluation.getTotalQuestions() == 0) return 0;
                return (evaluation.getNoCount() * 100.0) / evaluation.getTotalQuestions();
            
            case "TOTAL_QUESTIONS":
                return evaluation.getTotalQuestions();
            
            default:
                log.warn("Unknown evaluation field: {}, returning 0", fieldName);
                return 0;
        }
    }
    
    /**
     * Apply comparison operator
     * 
     * @param value The value to compare
     * @param operator The comparison operator
     * @param threshold The threshold value
     * @return Result of comparison
     */
    private boolean applyOperator(double value, Rule.ComparisonOperator operator, Double threshold) {
        if (threshold == null) {
            log.warn("Threshold is null, returning false");
            return false;
        }
        
        switch (operator) {
            case GREATER_THAN:
                return value > threshold;
            
            case GREATER_THAN_OR_EQUAL:
                return value >= threshold;
            
            case LESS_THAN:
                return value < threshold;
            
            case LESS_THAN_OR_EQUAL:
                return value <= threshold;
            
            case EQUAL:
                return Math.abs(value - threshold) < 0.0001; // Handle floating point comparison
            
            case NOT_EQUAL:
                return Math.abs(value - threshold) >= 0.0001;
            
            default:
                log.warn("Unknown operator: {}, returning false", operator);
                return false;
        }
    }
    
    /**
     * Count YES answers from the answers map
     * 
     * @param answers Map of question IDs to answers
     * @return Count of YES answers
     */
    public int countYesAnswers(Map<String, String> answers) {
        return (int) answers.values().stream()
            .filter(answer -> "YES".equalsIgnoreCase(answer))
            .count();
    }
    
    /**
     * Count NO answers from the answers map
     * 
     * @param answers Map of question IDs to answers
     * @return Count of NO answers
     */
    public int countNoAnswers(Map<String, String> answers) {
        return (int) answers.values().stream()
            .filter(answer -> "NO".equalsIgnoreCase(answer))
            .count();
    }
}
