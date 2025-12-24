package com.vendor.rules.repository;

import com.vendor.rules.model.Rule;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Rule entity.
 * Provides database operations for rules management.
 */
@Repository
public interface RuleRepository extends MongoRepository<Rule, String> {
    
    /**
     * Find all active rules ordered by priority
     * @return List of active rules in priority order
     */
    List<Rule> findByActiveOrderByPriority(boolean active);
    
    /**
     * Find active rule by name
     * @param ruleName Name of the rule
     * @return Optional containing the rule if found
     */
    Optional<Rule> findByRuleNameAndActive(String ruleName, boolean active);
    
    /**
     * Find rules by type
     * @param ruleType Type of rule
     * @param active Active status
     * @return List of rules of specified type
     */
    List<Rule> findByRuleTypeAndActiveOrderByPriority(Rule.RuleType ruleType, boolean active);
    
    /**
     * Find rules by evaluation field
     * @param evaluationField Field to evaluate
     * @param active Active status
     * @return List of rules for that field
     */
    List<Rule> findByEvaluationFieldAndActive(String evaluationField, boolean active);
}
