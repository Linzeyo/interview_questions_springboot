package uno.linze.interview_questions.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import uno.linze.interview_questions.domain.Answer;
import uno.linze.interview_questions.domain.Question;

import java.util.List;

/**
 * @author wangy
 * @description 针对表【question】的数据库操作Mapper
 * @createDate 2025-09-23 14:15:52
 * @Entity generator.domain.Question
 */
public interface QuestionMapper extends BaseMapper<Question> {

    /**
     * 根据难度查询题目列表
     * @param difficulty 难度等级
     * @return 题目列表
     */
    @Select("select * from question where difficulty=#{difficulty}")
    List<Question> selectByDifficultyList(int difficulty);

    /**
     * 根据题目ID查询所有关联的答案
     * @param questionId 题目ID
     * @return 答案列表
     */
    @Select("SELECT a.id, a.content, a.vote_count FROM answer a JOIN answer_question_relation aqr ON a.id = aqr.answer_id WHERE aqr.question_id = #{questionId}")
    List<Answer> selectAnswersByQuestionId(@Param("questionId") int questionId);

    /**
     * 根据题目ID查询单个题目详情
     * @param questionId 题目ID
     * @return 题目对象
     */
    @Select("SELECT * FROM question q WHERE q.id = #{questionId}")
    Question getQuestionById(@Param("questionId") int questionId);

    /**
     * 插入新的题目记录
     * @param question 题目对象
     */
    @Insert("INSERT INTO question (original_id, title, difficulty, view_num, category_id) VALUES (#{originalId}, #{title}, #{difficulty}, #{viewNum}, #{categoryId})")
    void insertQuestion(Question question);

    /**
     * 更新指定题目的浏览量
     * @param questionId 题目ID
     * @param viewNum 新的浏览量
     */
    @Update("UPDATE question SET view_num = #{viewNum} WHERE id = #{questionId}")
    void updateViewNum(@Param("questionId") int questionId, @Param("viewNum") int viewNum);

    /**
     * 更新指定题目的浏览量+1
     * @param questionId 题目ID
     */
    @Update("UPDATE question SET view_num = view_num+1 WHERE id = #{questionId}")
    void incrementViewNum(@Param("questionId") int questionId);


    /**
     * 根据难度和分类ID查询题目列表
     * @param difficulty 难度等级
     * @param categoryId 分类ID
     * @return 符合条件的题目列表
     */
    @Select("SELECT * FROM question WHERE difficulty = #{difficulty} AND category_id = #{categoryId}")
    List<Question> selectQuestionsByDifficultyAndCategory(@Param("difficulty") int difficulty, @Param("categoryId") int categoryId);

    /**
     * 根据分类ID查询题目列表
     * @param categoryId 分类ID
     * @return 符合条件的题目列表
     */
    @Select("SELECT * FROM question WHERE category_id = #{categoryId}")
    List<Question> selectQuestionsByCategory(@Param("categoryId") int categoryId);

    /**
     * 根据标签ID查询题目列表
     * @param tagId 标签ID
     * @return 与该标签关联的题目列表
     */
    @Select("SELECT q.* FROM question q JOIN question_tag_relation qtr ON q.id = qtr.question_id WHERE qtr.tag_id = #{tagId}")
    List<Question> selectQuestionsByTag(@Param("tagId") int tagId);
}