package uno.linze.interview_questions.domain;

import lombok.Data;

import java.util.List;

/**
 * 
 * @TableName question
 */
@Data
public class Question {
    /**
     * 题目唯一ID，主键，自增
     */
    private Integer id;

    /**
     * JSON文件中题目的原始ID，用于去重
     */
    private String originalId;

    /**
     * 题目内容
     */
    private String title;

    /**
     * 难度等级，如1、2、3
     */
    private Integer difficulty;

    /**
     * 浏览量
     */
    private Integer viewNum;

    /**
     * 关联到question_category表的分类ID
     */
    private Integer categoryId;


//    /**
//     * 题目相关的答案列表
//     */
//    private List<Answer> answers;
}