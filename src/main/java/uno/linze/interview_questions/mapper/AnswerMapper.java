package uno.linze.interview_questions.mapper;

import uno.linze.interview_questions.domain.Answer;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Insert;


import java.util.List;

/**
 * @author wangy
 * @description 针对表【answer】的数据库操作Mapper
 * @createDate 2025-09-23 14:15:52
 * @Entity generator.domain.Answer
 */
public interface AnswerMapper extends BaseMapper<Answer> {

    /**
     * 根据题目ID查询所有答案，并按点赞数降序排列
     * @param questionId 题目ID
     * @return 答案列表，按点赞数排序
     */
    @Select("SELECT a.* FROM answer a JOIN answer_question_relation aqr ON a.id = aqr.answer_id WHERE aqr.question_id = #{questionId} ORDER BY a.vote_count DESC")
    List<Answer> selectAnswersByQuestionIdOrderByVote(@Param("questionId") int questionId);

    /**
     * 更新指定答案的点赞数
     * @param answerId 答案ID
     * @param voteCount 新的点赞数
     */
    @Update("UPDATE answer SET vote_count = #{voteCount} WHERE id = #{answerId}")
    void updateVoteCount(@Param("answerId") int answerId, @Param("voteCount") int voteCount);

    /**
     * 为指定答案增加点赞数（原子操作）
     * @param answerId 答案ID
     */
    @Update("UPDATE answer SET vote_count = vote_count + 1 WHERE id = #{answerId}")
    void incrementVoteCount(@Param("answerId") int answerId);

    /**
     * 插入一条新的答案，并与一个问题建立关联。
     * 这是一个自定义方法，MyBatis-Plus默认不支持这种多表操作，因此需要手动编写SQL。
     * @param answerId 答案ID
     * @param questionId 问题ID
     */
    @Insert("INSERT INTO answer_question_relation (answer_id, question_id) VALUES (#{answerId}, #{questionId})")
    void associateAnswerWithQuestion(@Param("answerId") int answerId, @Param("questionId") int questionId);

    /**
     * 更新答案的点赞数（增加）
     * @param answerId 答案ID
     * @return 更新的行数
     */
    @Update("UPDATE answer SET vote_count = vote_count + 1 WHERE id = #{answerId}")
    int incrementAnswerVoteCount(@Param("answerId") Integer answerId);

    /**
     * 更新答案的点赞数（减少）
     * @param answerId 答案ID
     * @return 更新的行数
     */
    @Update("UPDATE answer SET vote_count = vote_count - 1 WHERE id = #{answerId}")
    int decrementAnswerVoteCount(@Param("answerId") Integer answerId);

}