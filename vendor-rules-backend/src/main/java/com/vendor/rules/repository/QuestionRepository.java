package com.vendor.rules.repository;

import com.vendor.rules.model.Question;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Question entity.
 * Provides database operations for questions management.
 */
@Repository
public interface QuestionRepository extends MongoRepository<Question, String> {
    
    /**
     * Find all active questions ordered by display order
     * @return List of active questions
     */
    List<Question> findByActiveOrderByDisplayOrder(boolean active);
    
    /**
     * Find questions by category
     * @param category Category name
     * @return List of questions in that category
     */
    List<Question> findByCategoryAndActive(String category, boolean active);
    
    /**
     * Find questions by answer type
     * @param answerType Type of answer expected
     * @return List of questions with that answer type
     */
    List<Question> findByAnswerTypeAndActive(Question.AnswerType answerType, boolean active);
    
    /**
     * Count active questions
     * @return Count of active questions
     */
    long countByActive(boolean active);
}
