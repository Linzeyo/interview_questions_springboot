package uno.linze.interview_questions.mapper;

import uno.linze.interview_questions.domain.AnswerQuestionRelation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author wangy
 * @description 针对表【answer_question_relation】的数据库操作Mapper
 * @createDate 2025-09-23 14:15:52
 * @Entity generator.domain.AnswerQuestionRelation
 */
public interface AnswerQuestionRelationMapper extends BaseMapper<AnswerQuestionRelation> {

    /**
     * 根据题目ID查询所有关联的答案ID。
     * @param questionId 题目ID
     * @return 答案ID列表
     */
    @Select("SELECT answer_id FROM answer_question_relation WHERE question_id = #{questionId}")
    List<Integer> selectAnswerIdsByQuestionId(@Param("questionId") int questionId);

    /**
     * 根据答案ID查询所有关联的题目ID。
     * @param answerId 答案ID
     * @return 题目ID列表
     */
    @Select("SELECT question_id FROM answer_question_relation WHERE answer_id = #{answerId}")
    List<Integer> selectQuestionIdsByAnswerId(@Param("answerId") int answerId);

    /**
     * 根据题目ID和答案ID查询是否存在关联关系。
     * @param questionId 题目ID
     * @param answerId 答案ID
     * @return 如果存在返回 true，否则返回 false
     */
    @Select("SELECT COUNT(*) > 0 FROM answer_question_relation WHERE question_id = #{questionId} AND answer_id = #{answerId}")
    boolean existsRelation(@Param("questionId") int questionId, @Param("answerId") int answerId);

    /**
     * 根据题目ID删除所有关联的答案关系。
     * @param questionId 题目ID
     * @return 删除的记录数
     */
    @Delete("DELETE FROM answer_question_relation WHERE question_id = #{questionId}")
    int deleteByQuestionId(@Param("questionId") int questionId);

    /**
     * 根据答案ID删除所有关联的题目关系。
     * @param answerId 答案ID
     * @return 删除的记录数
     */
    @Delete("DELETE FROM answer_question_relation WHERE answer_id = #{answerId}")
    int deleteByAnswerId(@Param("answerId") int answerId);

    /**
     * 插入一条新的题目与答案的关联关系。
     * @param questionId 题目ID
     * @param answerId 答案ID
     */
    @Insert("INSERT INTO answer_question_relation (question_id, answer_id) VALUES (#{questionId}, #{answerId})")
    void insertRelation(@Param("questionId") int questionId, @Param("answerId") int answerId);

}