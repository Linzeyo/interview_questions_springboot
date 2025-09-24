package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 用户答案收藏表
 * @TableName user_favorite_answer
 */
@Data
public class UserFavoriteAnswer {
    /**
     * 
     */
    private Integer id;

    /**
     * 收藏答案的用户ID
     */
    private Integer userId;

    /**
     * 被收藏的答案ID
     */
    private Integer answerId;
}