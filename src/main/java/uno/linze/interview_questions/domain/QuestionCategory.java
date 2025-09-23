package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 
 * @TableName question_category
 */
@Data
public class QuestionCategory {
    /**
     * 分类唯一ID，主键，自增
     */
    private Integer id;

    /**
     * 分类名称，如“后端”
     */
    private String categoryName;
}