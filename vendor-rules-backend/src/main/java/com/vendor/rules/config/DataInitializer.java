package com.vendor.rules.config;

import com.vendor.rules.model.Question;
import com.vendor.rules.model.Rule;
import com.vendor.rules.repository.QuestionRepository;
import com.vendor.rules.repository.RuleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * Data initializer for seeding sample questions and rules.
 * This runs on application startup to ensure sample data is available.
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {
    
    @Bean
    CommandLineRunner initDatabase(QuestionRepository questionRepository, 
                                   RuleRepository ruleRepository) {
        return args -> {
            log.info("Initializing database with sample data...");
            
            // Check if data already exists
            if (questionRepository.count() == 0) {
                initializeQuestions(questionRepository);
            } else {
                log.info("Questions already exist, skipping question initialization");
            }
            
            if (ruleRepository.count() == 0) {
                initializeRules(ruleRepository);
            } else {
                log.info("Rules already exist, skipping rule initialization");
            }
            
            log.info("Database initialization complete");
        };
    }
    
    private void initializeQuestions(QuestionRepository repository) {
        log.info("Creating sample questions...");
        
        List<Question> questions = Arrays.asList(
            Question.builder()
                .questionText("Does the vendor provide critical infrastructure services?")
                .answerType(Question.AnswerType.YES_NO)
                .active(true)
                .displayOrder(1)
                .category("Infrastructure")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build(),
            
            Question.builder()
                .questionText("Does the vendor have access to sensitive customer data?")
                .answerType(Question.AnswerType.YES_NO)
                .active(true)
                .displayOrder(2)
                .category("Data Security")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build(),
            
            Question.builder()
                .questionText("Is the vendor a sole source supplier?")
                .answerType(Question.AnswerType.YES_NO)
                .active(true)
                .displayOrder(3)
                .category("Supply Chain")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build(),
            
            Question.builder()
                .questionText("Does the vendor support business-critical applications?")
                .answerType(Question.AnswerType.YES_NO)
                .active(true)
                .displayOrder(4)
                .category("Operations")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build(),
            
            Question.builder()
                .questionText("Does the vendor have a history of security incidents?")
                .answerType(Question.AnswerType.YES_NO)
                .active(true)
                .displayOrder(5)
                .category("Risk Assessment")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build(),
            
            Question.builder()
                .questionText("Is the vendor's annual contract value greater than $1 million?")
                .answerType(Question.AnswerType.YES_NO)
                .active(true)
                .displayOrder(6)
                .category("Financial")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build(),
            
            Question.builder()
                .questionText("Does the vendor require 24/7 availability?")
                .answerType(Question.AnswerType.YES_NO)
                .active(true)
                .displayOrder(7)
                .category("Service Level")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build(),
            
            Question.builder()
                .questionText("Is the vendor integrated with core business systems?")
                .answerType(Question.AnswerType.YES_NO)
                .active(true)
                .displayOrder(8)
                .category("Integration")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build()
        );
        
        repository.saveAll(questions);
        log.info("Created {} sample questions", questions.size());
    }
    
    private void initializeRules(RuleRepository repository) {
        log.info("Creating sample rules...");
        
        List<Rule> rules = Arrays.asList(
            // Primary rule: 3 or more YES answers = CRITICAL
            Rule.builder()
                .ruleName("Critical Vendor Threshold Rule")
                .description("Vendor is classified as CRITICAL if they have 3 or more YES answers")
                .ruleType(Rule.RuleType.THRESHOLD)
                .evaluationField("YES_COUNT")
                .operator(Rule.ComparisonOperator.GREATER_THAN_OR_EQUAL)
                .thresholdValue(3.0)
                .resultIfTrue(Rule.VendorClassification.CRITICAL)
                .resultIfFalse(Rule.VendorClassification.NON_CRITICAL)
                .priority(1)
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build(),
            
            // Secondary rule: 75% or more YES answers = CRITICAL (inactive by default)
            Rule.builder()
                .ruleName("Critical Vendor Percentage Rule")
                .description("Vendor is classified as CRITICAL if 75% or more answers are YES")
                .ruleType(Rule.RuleType.PERCENTAGE)
                .evaluationField("YES_PERCENTAGE")
                .operator(Rule.ComparisonOperator.GREATER_THAN_OR_EQUAL)
                .thresholdValue(75.0)
                .resultIfTrue(Rule.VendorClassification.CRITICAL)
                .resultIfFalse(Rule.VendorClassification.NON_CRITICAL)
                .priority(2)
                .active(false)  // Inactive by default
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build(),
            
            // Alternative rule: 5 or more YES answers = CRITICAL (for testing)
            Rule.builder()
                .ruleName("High Threshold Critical Vendor Rule")
                .description("Vendor is classified as CRITICAL if they have 5 or more YES answers")
                .ruleType(Rule.RuleType.THRESHOLD)
                .evaluationField("YES_COUNT")
                .operator(Rule.ComparisonOperator.GREATER_THAN_OR_EQUAL)
                .thresholdValue(5.0)
                .resultIfTrue(Rule.VendorClassification.CRITICAL)
                .resultIfFalse(Rule.VendorClassification.NON_CRITICAL)
                .priority(3)
                .active(false)  // Inactive by default
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .updatedBy("System")
                .build()
        );
        
        repository.saveAll(rules);
        log.info("Created {} sample rules", rules.size());
    }
}
