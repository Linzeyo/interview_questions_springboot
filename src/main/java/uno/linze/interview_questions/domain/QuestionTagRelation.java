package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 
 * @TableName question_tag_relation
 */
@Data
public class QuestionTagRelation {
    /**
     * 关联表唯一ID，主键，自增
     */
    private Integer id;

    /**
     * 关联到question表的自增题目ID
     */
    private Integer questionId;

    /**
     * 关联到question_tag表的自增标签ID
     */
    private Integer tagId;
}