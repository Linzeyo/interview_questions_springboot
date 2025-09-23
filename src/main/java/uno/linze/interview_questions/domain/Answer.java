package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 
 * @TableName answer
 */
@Data
public class Answer {
    /**
     * 答案唯一ID，主键，自增
     */
    private Integer id;

    /**
     * 答案内容
     */
    private String content;

    /**
     * 答案点赞数量
     */
    private Integer voteCount;
}