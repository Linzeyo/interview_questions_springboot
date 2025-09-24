package uno.linze.interview_questions.domain;

import java.util.Date;
import lombok.Data;

/**
 * 评论表
 * @TableName comment
 */
@Data
public class Comment {
    /**
     * 评论的唯一ID
     */
    private Integer id;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 发表评论的用户ID
     */
    private Integer userId;

    /**
     * 评论所属的答案ID
     */
    private Integer answerId;

    /**
     * 如果这是对另一条评论的回复，则为父评论的ID
     */
    private Integer parentCommentId;

    /**
     * 评论点赞数量
     */
    private Integer voteCount;

    /**
     * 评论创建时间
     */
    private Date createdAt;
}