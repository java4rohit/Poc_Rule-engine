package com.vendor.rules.dto;

import com.vendor.rules.model.Question;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Data Transfer Object for Question entity.
 * Used to transfer question data between frontend and backend.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDTO {
    
    private String id;
    
    @NotBlank(message = "Question text is required")
    private String questionText;
    
    @NotNull(message = "Answer type is required")
    private Question.AnswerType answerType;
    
    private boolean active;
    
    private int displayOrder;
    
    private String category;
    
    /**
     * Convert DTO to Entity
     */
    public Question toEntity() {
        return Question.builder()
                .id(this.id)
                .questionText(this.questionText)
                .answerType(this.answerType)
                .active(this.active)
                .displayOrder(this.displayOrder)
                .category(this.category)
                .build();
    }
    
    /**
     * Create DTO from Entity
     */
    public static QuestionDTO fromEntity(Question question) {
        return QuestionDTO.builder()
                .id(question.getId())
                .questionText(question.getQuestionText())
                .answerType(question.getAnswerType())
                .active(question.isActive())
                .displayOrder(question.getDisplayOrder())
                .category(question.getCategory())
                .build();
    }
}
