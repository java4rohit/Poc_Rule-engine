package com.vendor.rules.service;

import com.vendor.rules.dto.VendorEvaluationRequest;
import com.vendor.rules.dto.VendorEvaluationResponse;
import com.vendor.rules.engine.RuleEngine;
import com.vendor.rules.model.Rule;
import com.vendor.rules.model.VendorEvaluation;
import com.vendor.rules.repository.RuleRepository;
import com.vendor.rules.repository.VendorEvaluationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * Service class for vendor evaluation business logic.
 * Orchestrates the evaluation process using the rule engine.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class VendorEvaluationService {
    
    private final VendorEvaluationRepository evaluationRepository;
    private final RuleRepository ruleRepository;
    private final RuleEngine ruleEngine;
    
    /**
     * Evaluate a vendor based on their answers to questions
     * 
     * @param request The evaluation request containing vendor info and answers
     * @return The evaluation response with classification result
     */
    public VendorEvaluationResponse evaluateVendor(VendorEvaluationRequest request) {
        try {
            log.info("Starting vendor evaluation for: {}", request.getVendorId());
            
            // Create vendor evaluation entity
            VendorEvaluation evaluation = createEvaluation(request);
            
            // Get active rules sorted by priority
            List<Rule> activeRules = ruleRepository.findByActiveOrderByPriority(true);
             
            if (activeRules.isEmpty()) {
                log.warn("No active rules found for evaluation");
                return buildErrorResponse(request.getVendorId(), request.getVendorName(), 
                    "No active rules configured in the system");
            }
            
            // Evaluate rules in priority order
            Rule appliedRule = null;
            boolean ruleMatched = false;
            
            for (Rule rule : activeRules) {
                if (ruleEngine.evaluateRule(rule, evaluation)) {
                    appliedRule = rule;
                    ruleMatched = true;
                    evaluation.setClassification(rule.getResultIfTrue());
                    break;
                } else if (rule.getResultIfFalse() != null && 
                          rule.getResultIfFalse() != Rule.VendorClassification.UNDEFINED) {
                    // Use the false result if defined and this is the last rule
                    if (activeRules.indexOf(rule) == activeRules.size() - 1) {
                        appliedRule = rule;
                        evaluation.setClassification(rule.getResultIfFalse());
                        ruleMatched = false;
                        break;
                    }
                }
            }
            
            // If no rule matched, use default classification
            if (appliedRule == null) {
                evaluation.setClassification(Rule.VendorClassification.UNDEFINED);
                evaluation.setClassificationReason("No rules matched the evaluation criteria");
            } else {
                evaluation.setAppliedRuleId(appliedRule.getId());
                evaluation.setAppliedRuleName(appliedRule.getRuleName());
                evaluation.setClassificationReason(buildClassificationReason(appliedRule, evaluation, ruleMatched));
            }
            
            // Set evaluation status and timestamp
            evaluation.setStatus(VendorEvaluation.EvaluationStatus.COMPLETED);
            evaluation.setEvaluatedAt(LocalDateTime.now());
            
            // Save evaluation to database
            VendorEvaluation savedEvaluation = evaluationRepository.save(evaluation);
            
            // Build and return response
            return buildSuccessResponse(savedEvaluation, appliedRule);
            
        } catch (Exception e) {
            log.error("Error evaluating vendor: {}", request.getVendorId(), e);
            return buildErrorResponse(request.getVendorId(), request.getVendorName(), 
                "Evaluation failed: " + e.getMessage());
        }
    }
    
    /**
     * Get evaluation history for a vendor
     * 
     * @param vendorId The vendor ID
     * @return List of past evaluations
     */
    public List<VendorEvaluation> getVendorHistory(String vendorId) {
        return evaluationRepository.findByVendorIdOrderByEvaluatedAtDesc(vendorId);
    }
    
    /**
     * Get the latest evaluation for a vendor
     * 
     * @param vendorId The vendor ID
     * @return Latest evaluation or null
     */
    public VendorEvaluation getLatestEvaluation(String vendorId) {
        return evaluationRepository.findFirstByVendorIdOrderByEvaluatedAtDesc(vendorId);
    }
    
    /**
     * Create VendorEvaluation entity from request
     */
    private VendorEvaluation createEvaluation(VendorEvaluationRequest request) {
        int yesCount = ruleEngine.countYesAnswers(request.getAnswers());
        int noCount = ruleEngine.countNoAnswers(request.getAnswers());
        
        return VendorEvaluation.builder()
                .vendorId(request.getVendorId())
                .vendorName(request.getVendorName())
                .answers(request.getAnswers())
                .yesCount(yesCount)
                .noCount(noCount)
                .totalQuestions(request.getAnswers().size())
                .evaluatedBy(request.getEvaluatedBy())
                .metadata(request.getMetadata())
                .build();
    }
    
    /**
     * Build classification reason string
     */
    private String buildClassificationReason(Rule rule, VendorEvaluation evaluation, boolean ruleMatched) {
        StringBuilder reason = new StringBuilder();
        reason.append("Vendor classified as ").append(evaluation.getClassification());
        reason.append(" based on rule '").append(rule.getRuleName()).append("'. ");
        
        if (ruleMatched) {
            reason.append("Condition met: ");
        } else {
            reason.append("Default classification applied: ");
        }
        
        reason.append(rule.getEvaluationField()).append(" ");
        reason.append(rule.getOperator().toString().replace("_", " ").toLowerCase());
        reason.append(" ").append(rule.getThresholdValue());
        reason.append(". (Actual: YES=").append(evaluation.getYesCount());
        reason.append(", NO=").append(evaluation.getNoCount()).append(")");
        
        return reason.toString();
    }
    
    /**
     * Build success response
     */
    private VendorEvaluationResponse buildSuccessResponse(VendorEvaluation evaluation, Rule appliedRule) {
        // Calculate statistics
        double yesPercentage = evaluation.getTotalQuestions() > 0 ? 
            (evaluation.getYesCount() * 100.0) / evaluation.getTotalQuestions() : 0;
        
        VendorEvaluationResponse.EvaluationStatistics stats = VendorEvaluationResponse.EvaluationStatistics.builder()
                .totalQuestions(evaluation.getTotalQuestions())
                .yesCount(evaluation.getYesCount())
                .noCount(evaluation.getNoCount())
                .yesPercentage(yesPercentage)
                .answers(evaluation.getAnswers())
                .build();
        
        // Build applied rule info if available
        VendorEvaluationResponse.AppliedRuleInfo ruleInfo = null;
        if (appliedRule != null) {
            ruleInfo = VendorEvaluationResponse.AppliedRuleInfo.builder()
                    .ruleId(appliedRule.getId())
                    .ruleName(appliedRule.getRuleName())
                    .ruleDescription(appliedRule.getDescription())
                    .thresholdValue(appliedRule.getThresholdValue())
                    .operator(appliedRule.getOperator().toString())
                    .build();
        }
        
        return VendorEvaluationResponse.builder()
                .evaluationId(evaluation.getId())
                .vendorId(evaluation.getVendorId())
                .vendorName(evaluation.getVendorName())
                .classification(evaluation.getClassification())
                .classificationReason(evaluation.getClassificationReason())
                .statistics(stats)
                .appliedRule(ruleInfo)
                .evaluatedAt(evaluation.getEvaluatedAt())
                .success(true)
                .build();
    }
    
    /**
     * Build error response
     */
    private VendorEvaluationResponse buildErrorResponse(String vendorId, String vendorName, String errorMessage) {
        return VendorEvaluationResponse.builder()
                .vendorId(vendorId)
                .vendorName(vendorName)
                .classification(Rule.VendorClassification.UNDEFINED)
                .classificationReason("Evaluation failed")
                .success(false)
                .errorMessage(errorMessage)
                .evaluatedAt(LocalDateTime.now())
                .build();
    }
}
