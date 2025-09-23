package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 
 * @TableName answer_question_relation
 */
@Data
public class AnswerQuestionRelation {
    /**
     * 关联表唯一ID，主键，自增
     */
    private Integer id;

    /**
     * 关联到answer表的答案ID
     */
    private Integer answerId;

    /**
     * 关联到question表的题目ID
     */
    private Integer questionId;
}