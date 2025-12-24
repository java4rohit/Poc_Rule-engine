package com.vendor.rules.controller;

import com.vendor.rules.dto.RuleDTO;
import com.vendor.rules.service.RuleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * REST Controller for managing rules.
 * Provides endpoints for rule CRUD operations.
 */
@RestController
@RequestMapping("/api/rules")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Configure appropriately for production
@Slf4j
public class RuleController {
    
    private final RuleService ruleService;
    
    /**
     * Get all rules
     * Used for admin management
     * 
     * @return List of all rules
     */
    @GetMapping
    public ResponseEntity<List<RuleDTO>> getAllRules() {
        log.info("Fetching all rules");
        List<RuleDTO> rules = ruleService.getAllRules();
        return ResponseEntity.ok(rules);
    }
    
    /**
     * Get active rules only
     * 
     * @return List of active rules
     */
    @GetMapping("/active")
    public ResponseEntity<List<RuleDTO>> getActiveRules() {
        log.info("Fetching active rules");
        List<RuleDTO> rules = ruleService.getActiveRules();
        return ResponseEntity.ok(rules);
    }
    
    /**
     * Get rule by ID
     * 
     * @param id Rule ID
     * @return Rule details or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<RuleDTO> getRuleById(@PathVariable String id) {
        log.info("Fetching rule with ID: {}", id);
        RuleDTO rule = ruleService.getRuleById(id);
        
        if (rule != null) {
            return ResponseEntity.ok(rule);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Create a new rule
     * Allows business users to add new rules
     * 
     * @param ruleDTO Rule data
     * @return Created rule with 201 status
     */
    @PostMapping
    public ResponseEntity<RuleDTO> createRule(@Valid @RequestBody RuleDTO ruleDTO) {
        log.info("Creating new rule: {}", ruleDTO.getRuleName());
        RuleDTO createdRule = ruleService.createRule(ruleDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRule);
    }
    
    /**
     * Update an existing rule
     * Allows business users to modify rules
     * 
     * @param id Rule ID
     * @param ruleDTO Updated rule data
     * @return Updated rule or 404 if not found
     */
    @PutMapping("/{id}")
    public ResponseEntity<RuleDTO> updateRule(
            @PathVariable String id,
            @Valid @RequestBody RuleDTO ruleDTO) {
        
        log.info("Updating rule with ID: {}", id);
        RuleDTO updatedRule = ruleService.updateRule(id, ruleDTO);
        
        if (updatedRule != null) {
            return ResponseEntity.ok(updatedRule);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Delete a rule
     * 
     * @param id Rule ID
     * @return 204 No Content on success, 404 if not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRule(@PathVariable String id) {
        log.info("Deleting rule with ID: {}", id);
        
        if (ruleService.deleteRule(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Toggle rule active status
     * Allows enabling/disabling rules without deletion
     * 
     * @param id Rule ID
     * @return Updated rule or 404 if not found
     */
    @PatchMapping("/{id}/toggle-status")
    public ResponseEntity<RuleDTO> toggleRuleStatus(@PathVariable String id) {
        log.info("Toggling status for rule with ID: {}", id);
        RuleDTO updatedRule = ruleService.toggleRuleStatus(id);
        
        if (updatedRule != null) {
            return ResponseEntity.ok(updatedRule);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
