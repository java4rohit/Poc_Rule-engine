package com.vendor.rules.service;

import com.vendor.rules.dto.RuleDTO;
import com.vendor.rules.model.Rule;
import com.vendor.rules.repository.RuleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing rules.
 * Provides business logic for rule CRUD operations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class RuleService {
    
    private final RuleRepository ruleRepository;
    
    /**
     * Get all rules (including inactive)
     * 
     * @return List of all rules as DTOs
     */
    public List<RuleDTO> getAllRules() {
        log.debug("Fetching all rules");
        List<Rule> rules = ruleRepository.findAll();
        return rules.stream()
                .map(RuleDTO::fromEntity)
                .collect(Collectors.toList());
    }
    
    /**
     * Get all active rules
     * 
     * @return List of active rules as DTOs
     */
    public List<RuleDTO> getActiveRules() {
        log.debug("Fetching active rules");
        List<Rule> rules = ruleRepository.findByActiveOrderByPriority(true);
        return rules.stream()
                .map(RuleDTO::fromEntity)
                .collect(Collectors.toList());
    }
    
    /**
     * Get rule by ID
     * 
     * @param id Rule ID
     * @return Rule DTO or null if not found
     */
    public RuleDTO getRuleById(String id) {
        return ruleRepository.findById(id)
                .map(RuleDTO::fromEntity)
                .orElse(null);
    }
    
    /**
     * Create a new rule
     * 
     * @param ruleDTO Rule data
     * @return Created rule DTO
     */
    public RuleDTO createRule(RuleDTO ruleDTO) {
        log.info("Creating new rule: {}", ruleDTO.getRuleName());
        
        Rule rule = ruleDTO.toEntity();
        rule.setCreatedAt(LocalDateTime.now());
        rule.setUpdatedAt(LocalDateTime.now());
        
        // Set default values if not provided
        if (rule.getRuleType() == null) {
            rule.setRuleType(Rule.RuleType.THRESHOLD);
        }
        if (rule.getResultIfFalse() == null) {
            rule.setResultIfFalse(Rule.VendorClassification.NON_CRITICAL);
        }
        
        Rule savedRule = ruleRepository.save(rule);
        return RuleDTO.fromEntity(savedRule);
    }
    
    /**
     * Update an existing rule
     * 
     * @param id Rule ID
     * @param ruleDTO Updated rule data
     * @return Updated rule DTO or null if not found
     */
    public RuleDTO updateRule(String id, RuleDTO ruleDTO) {
        log.info("Updating rule: {}", id);
        
        return ruleRepository.findById(id)
                .map(existingRule -> {
                    existingRule.setRuleName(ruleDTO.getRuleName());
                    existingRule.setDescription(ruleDTO.getDescription());
                    existingRule.setRuleType(ruleDTO.getRuleType());
                    existingRule.setEvaluationField(ruleDTO.getEvaluationField());
                    existingRule.setOperator(ruleDTO.getOperator());
                    existingRule.setThresholdValue(ruleDTO.getThresholdValue());
                    existingRule.setResultIfTrue(ruleDTO.getResultIfTrue());
                    existingRule.setResultIfFalse(ruleDTO.getResultIfFalse());
                    existingRule.setPriority(ruleDTO.getPriority());
                    existingRule.setActive(ruleDTO.isActive());
                    existingRule.setUpdatedAt(LocalDateTime.now());
                    
                    Rule savedRule = ruleRepository.save(existingRule);
                    return RuleDTO.fromEntity(savedRule);
                })
                .orElse(null);
    }
    
    /**
     * Delete a rule
     * 
     * @param id Rule ID
     * @return true if deleted, false if not found
     */
    public boolean deleteRule(String id) {
        log.info("Deleting rule: {}", id);
        
        if (ruleRepository.existsById(id)) {
            ruleRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    /**
     * Toggle rule active status
     * 
     * @param id Rule ID
     * @return Updated rule DTO or null if not found
     */
    public RuleDTO toggleRuleStatus(String id) {
        log.info("Toggling status for rule: {}", id);
        
        return ruleRepository.findById(id)
                .map(rule -> {
                    rule.setActive(!rule.isActive());
                    rule.setUpdatedAt(LocalDateTime.now());
                    Rule savedRule = ruleRepository.save(rule);
                    return RuleDTO.fromEntity(savedRule);
                })
                .orElse(null);
    }
}
