package uno.linze.interview_questions.mapper;

import uno.linze.interview_questions.domain.QuestionTag;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author wangy
 * @description 针对表【question_tag】的数据库操作Mapper
 * @createDate 2025-09-23 14:15:52
 * @Entity generator.domain.QuestionTag
 */
public interface QuestionTagMapper extends BaseMapper<QuestionTag> {

    /**
     * 根据题目ID查询所有关联的标签。
     * 该方法通过连接 question_tag_relation 和 question_tag 表来实现。
     * @param questionId 题目ID
     * @return 该题目关联的所有标签列表
     */
    @Select("SELECT qt.* FROM question_tag qt JOIN question_tag_relation qtr ON qt.id = qtr.tag_id WHERE qtr.question_id = #{questionId}")
    List<QuestionTag> selectTagsByQuestionId(@Param("questionId") int questionId);

    /**
     * 为一个题目和多个标签建立关联关系。
     * 此方法需要循环调用或使用 foreach 标签来批量插入。
     * @param questionId 题目ID
     * @param tagId 标签ID
     */
    @Insert("INSERT INTO question_tag_relation (question_id, tag_id) VALUES (#{questionId}, #{tagId})")
    void associateQuestionWithTag(@Param("questionId") int questionId, @Param("tagId") int tagId);

    /**
     * 批量插入题目与标签的关联关系。
     * 这是一个自定义方法，需要通过XML来完成，因此这里只定义接口。
     * @param questionId 题目ID
     * @param tagIds 标签ID列表
     */
    // 该方法通常需要在XML映射文件中使用<foreach>标签实现批量插入
    // void associateQuestionWithTags(@Param("questionId") int questionId, @Param("tagIds") List<Integer> tagIds);
}