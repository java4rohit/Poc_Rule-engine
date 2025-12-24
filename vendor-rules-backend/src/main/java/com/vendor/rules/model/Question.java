package com.vendor.rules.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * Question entity representing configurable questions for vendor evaluation.
 * Each question can be dynamically configured by business users.
 */
@Document(collection = "questions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    
    @Id
    private String id;
    
    /**
     * The actual question text displayed to users
     */
    private String questionText;
    
    /**
     * Type of answer expected (currently only YES_NO supported)
     */
    private AnswerType answerType;
    
    /**
     * Flag to enable/disable questions without deletion
     */
    private boolean active;
    
    /**
     * Order in which questions should be displayed
     */
    private int displayOrder;
    
    /**
     * Optional category for grouping questions
     */
    private String category;
    
    /**
     * Timestamp when question was created
     */
    private LocalDateTime createdAt;
    
    /**
     * Timestamp when question was last updated
     */
    private LocalDateTime updatedAt;
    
    /**
     * User who created/last updated the question
     */
    private String updatedBy;
    
    /**
     * Enum for answer types - can be extended in future
     */
    public enum AnswerType {
        YES_NO,
        MULTIPLE_CHOICE,  // For future extension
        TEXT,             // For future extension
        NUMERIC           // For future extension
    }
}
