package com.vendor.rules.service;

import com.vendor.rules.dto.QuestionDTO;
import com.vendor.rules.model.Question;
import com.vendor.rules.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing questions.
 * Provides business logic for question CRUD operations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionService {
    
    private final QuestionRepository questionRepository;
    
    /**
     * Get all active questions ordered by display order
     * 
     * @return List of active questions as DTOs
     */
    public List<QuestionDTO> getActiveQuestions() {
        log.debug("Fetching all active questions");
        List<Question> questions = questionRepository.findByActiveOrderByDisplayOrder(true);
        return questions.stream()
                .map(QuestionDTO::fromEntity)
                .collect(Collectors.toList());
    }
    
    /**
     * Get all questions (including inactive)
     * 
     * @return List of all questions as DTOs
     */
    public List<QuestionDTO> getAllQuestions() {
        log.debug("Fetching all questions");
        List<Question> questions = questionRepository.findAll();
        return questions.stream()
                .map(QuestionDTO::fromEntity)
                .collect(Collectors.toList());
    }
    
    /**
     * Get question by ID
     * 
     * @param id Question ID
     * @return Question DTO or null if not found
     */
    public QuestionDTO getQuestionById(String id) {
        return questionRepository.findById(id)
                .map(QuestionDTO::fromEntity)
                .orElse(null);
    }
    
    /**
     * Create a new question
     * 
     * @param questionDTO Question data
     * @return Created question DTO
     */
    public QuestionDTO createQuestion(QuestionDTO questionDTO) {
        log.info("Creating new question: {}", questionDTO.getQuestionText());
        
        Question question = questionDTO.toEntity();
        question.setCreatedAt(LocalDateTime.now());
        question.setUpdatedAt(LocalDateTime.now());
        
        // Set default values if not provided
        if (question.getAnswerType() == null) {
            question.setAnswerType(Question.AnswerType.YES_NO);
        }
        
        Question savedQuestion = questionRepository.save(question);
        return QuestionDTO.fromEntity(savedQuestion);
    }
    
    /**
     * Update an existing question
     * 
     * @param id Question ID
     * @param questionDTO Updated question data
     * @return Updated question DTO or null if not found
     */
    public QuestionDTO updateQuestion(String id, QuestionDTO questionDTO) {
        log.info("Updating question: {}", id);
        
        return questionRepository.findById(id)
                .map(existingQuestion -> {
                    existingQuestion.setQuestionText(questionDTO.getQuestionText());
                    existingQuestion.setAnswerType(questionDTO.getAnswerType());
                    existingQuestion.setActive(questionDTO.isActive());
                    existingQuestion.setDisplayOrder(questionDTO.getDisplayOrder());
                    existingQuestion.setCategory(questionDTO.getCategory());
                    existingQuestion.setUpdatedAt(LocalDateTime.now());
                    
                    Question savedQuestion = questionRepository.save(existingQuestion);
                    return QuestionDTO.fromEntity(savedQuestion);
                })
                .orElse(null);
    }
    
    /**
     * Delete a question
     * 
     * @param id Question ID
     * @return true if deleted, false if not found
     */
    public boolean deleteQuestion(String id) {
        log.info("Deleting question: {}", id);
        
        if (questionRepository.existsById(id)) {
            questionRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    /**
     * Toggle question active status
     * 
     * @param id Question ID
     * @return Updated question DTO or null if not found
     */
    public QuestionDTO toggleQuestionStatus(String id) {
        log.info("Toggling status for question: {}", id);
        
        return questionRepository.findById(id)
                .map(question -> {
                    question.setActive(!question.isActive());
                    question.setUpdatedAt(LocalDateTime.now());
                    Question savedQuestion = questionRepository.save(question);
                    return QuestionDTO.fromEntity(savedQuestion);
                })
                .orElse(null);
    }
    
    /**
     * Get questions by category
     * 
     * @param category Category name
     * @return List of questions in that category
     */
    public List<QuestionDTO> getQuestionsByCategory(String category) {
        log.debug("Fetching questions for category: {}", category);
        List<Question> questions = questionRepository.findByCategoryAndActive(category, true);
        return questions.stream()
                .map(QuestionDTO::fromEntity)
                .collect(Collectors.toList());
    }
}
