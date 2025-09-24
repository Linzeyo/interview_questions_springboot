package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 用户已了解问题表
 * @TableName user_understood_question
 */
@Data
public class UserUnderstoodQuestion {
    /**
     * 
     */
    private Integer id;

    /**
     * 标记“已了解”的用户ID
     */
    private Integer userId;

    /**
     * 被标记的问题ID
     */
    private Integer questionId;
}