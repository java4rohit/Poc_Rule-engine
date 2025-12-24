package com.vendor.rules.controller;

import com.vendor.rules.dto.QuestionDTO;
import com.vendor.rules.service.QuestionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * REST Controller for managing questions.
 * Provides endpoints for question CRUD operations.
 */
@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Configure appropriately for production
@Slf4j
public class QuestionController {
    
    private final QuestionService questionService;
    
    /**
     * Get all active questions
     * Used by frontend to fetch questions for vendor evaluation
     * 
     * @return List of active questions
     */
    @GetMapping
    public ResponseEntity<List<QuestionDTO>> getActiveQuestions() {
        log.info("Fetching active questions");
        List<QuestionDTO> questions = questionService.getActiveQuestions();
        return ResponseEntity.ok(questions);
    }
    
    /**
     * Get all questions (including inactive)
     * Used for admin management
     * 
     * @return List of all questions
     */
    @GetMapping("/all")
    public ResponseEntity<List<QuestionDTO>> getAllQuestions() {
        log.info("Fetching all questions");
        List<QuestionDTO> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }
    
    /**
     * Get question by ID
     * 
     * @param id Question ID
     * @return Question details or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<QuestionDTO> getQuestionById(@PathVariable String id) {
        log.info("Fetching question with ID: {}", id);
        QuestionDTO question = questionService.getQuestionById(id);
        
        if (question != null) {
            return ResponseEntity.ok(question);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Create a new question
     * Allows business users to add new questions
     * 
     * @param questionDTO Question data
     * @return Created question with 201 status
     */
    @PostMapping
    public ResponseEntity<QuestionDTO> createQuestion(@Valid @RequestBody QuestionDTO questionDTO) {
        log.info("Creating new question");
        QuestionDTO createdQuestion = questionService.createQuestion(questionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdQuestion);
    }
    
    /**
     * Update an existing question
     * Allows business users to modify questions
     * 
     * @param id Question ID
     * @param questionDTO Updated question data
     * @return Updated question or 404 if not found
     */
    @PutMapping("/{id}")
    public ResponseEntity<QuestionDTO> updateQuestion(
            @PathVariable String id,
            @Valid @RequestBody QuestionDTO questionDTO) {
        
        log.info("Updating question with ID: {}", id);
        QuestionDTO updatedQuestion = questionService.updateQuestion(id, questionDTO);
        
        if (updatedQuestion != null) {
            return ResponseEntity.ok(updatedQuestion);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Delete a question
     * 
     * @param id Question ID
     * @return 204 No Content on success, 404 if not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable String id) {
        log.info("Deleting question with ID: {}", id);
        
        if (questionService.deleteQuestion(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Toggle question active status
     * Allows enabling/disabling questions without deletion
     * 
     * @param id Question ID
     * @return Updated question or 404 if not found
     */
    @PatchMapping("/{id}/toggle-status")
    public ResponseEntity<QuestionDTO> toggleQuestionStatus(@PathVariable String id) {
        log.info("Toggling status for question with ID: {}", id);
        QuestionDTO updatedQuestion = questionService.toggleQuestionStatus(id);
        
        if (updatedQuestion != null) {
            return ResponseEntity.ok(updatedQuestion);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Get questions by category
     * 
     * @param category Category name
     * @return List of questions in that category
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<QuestionDTO>> getQuestionsByCategory(@PathVariable String category) {
        log.info("Fetching questions for category: {}", category);
        List<QuestionDTO> questions = questionService.getQuestionsByCategory(category);
        return ResponseEntity.ok(questions);
    }
}
