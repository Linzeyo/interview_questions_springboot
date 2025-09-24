package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 问题审核表
 * @TableName question_audit
 */
@Data
public class QuestionAudit {
    /**
     * 
     */
    private Integer id;

    /**
     * 需要审核的问题ID
     */
    private Integer questionId;
}