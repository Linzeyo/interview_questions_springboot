package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 用户问题收藏表
 * @TableName user_favorite_question
 */
@Data
public class UserFavoriteQuestion {
    /**
     * 
     */
    private Integer id;

    /**
     * 收藏问题的用户ID
     */
    private Integer userId;

    /**
     * 被收藏的问题ID
     */
    private Integer questionId;
}