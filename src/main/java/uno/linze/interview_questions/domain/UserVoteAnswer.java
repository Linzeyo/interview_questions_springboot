package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 用户对答案的点赞记录表
 * @TableName user_vote_answer
 */
@Data
public class UserVoteAnswer {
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
    private Integer answerId;
}