package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 
 * @TableName question_tag
 */
@Data
public class QuestionTag {
    /**
     * 标签唯一ID，主键，自增
     */
    private Integer id;

    /**
     * 标签名称，去重后
     */
    private String tagName;
}