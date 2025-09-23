package uno.linze.interview_questions.mapper;

import uno.linze.interview_questions.domain.QuestionTagRelation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author wangy
 * @description 针对表【question_tag_relation】的数据库操作Mapper
 * @createDate 2025-09-23 14:15:52
 * @Entity generator.domain.QuestionTagRelation
 */
public interface QuestionTagRelationMapper extends BaseMapper<QuestionTagRelation> {

    /**
     * 根据题目ID查询所有关联的标签ID
     * @param questionId 题目ID
     * @return 标签ID列表
     */
    @Select("SELECT tag_id FROM question_tag_relation WHERE question_id = #{questionId}")
    List<Integer> selectTagIdsByQuestionId(@Param("questionId") int questionId);

    /**
     * 根据标签ID查询所有关联的题目ID
     * @param tagId 标签ID
     * @return 题目ID列表
     */
    @Select("SELECT question_id FROM question_tag_relation WHERE tag_id = #{tagId}")
    List<Integer> selectQuestionIdsByTagId(@Param("tagId") int tagId);

    /**
     * 根据题目ID删除所有关联关系
     * @param questionId 题目ID
     * @return 删除的记录数
     */
    @Delete("DELETE FROM question_tag_relation WHERE question_id = #{questionId}")
    int deleteByQuestionId(@Param("questionId") int questionId);

    /**
     * 根据标签ID删除所有关联关系
     * @param tagId 标签ID
     * @return 删除的记录数
     */
    @Delete("DELETE FROM question_tag_relation WHERE tag_id = #{tagId}")
    int deleteByTagId(@Param("tagId") int tagId);

    /**
     * 根据题目ID和标签ID删除特定的关联关系
     * @param questionId 题目ID
     * @param tagId 标签ID
     * @return 删除的记录数
     */
    @Delete("DELETE FROM question_tag_relation WHERE question_id = #{questionId} AND tag_id = #{tagId}")
    int deleteByQuestionAndTagId(@Param("questionId") int questionId, @Param("tagId") int tagId);
}