package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 用户对评论的点赞记录表
 * @TableName user_vote_comment
 */
@Data
public class UserVoteComment {
    /**
     * 
     */
    private Integer id;

    /**
     * 
     */
    private Integer userId;

    /**
     * 
     */
    private Integer commentId;
}