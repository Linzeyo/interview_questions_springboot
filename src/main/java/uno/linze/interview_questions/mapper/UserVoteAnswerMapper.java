package uno.linze.interview_questions.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import uno.linze.interview_questions.domain.UserVoteAnswer;

/**
 * @author wangy
 * @description 针对表【user_vote_answer(用户对答案的点赞记录表)】的数据库操作Mapper
 * @createDate 2025-09-24 11:10:35
 * @Entity generator.domain.UserVoteAnswer
 */
public interface UserVoteAnswerMapper extends BaseMapper<UserVoteAnswer> {



    /**
     * 取消点赞
     * 根据用户ID和答案ID删除点赞记录
     * @param userId 用户ID
     * @param answerId 答案ID
     * @return 删除的行数
     */
    @Delete("DELETE FROM user_vote_answer WHERE user_id = #{userId} AND answer_id = #{answerId}")
    int deleteVoteRecord(@Param("userId") Integer userId, @Param("answerId") Integer answerId);

    /**
     * 添加点赞记录
     * 插入用户ID和答案ID的点赞记录
     * @param userId 用户ID
     * @param answerId 答案ID
     * @return 插入的行数
     */
    @Insert("INSERT INTO user_vote_answer (user_id, answer_id) VALUES (#{userId}, #{answerId})")
    int insertVoteRecord(@Param("userId") Integer userId, @Param("answerId") Integer answerId);
    /**
     * 检查用户是否已经对某个答案点赞
     * @param userId 用户ID
     * @param answerId 答案ID
     * @return 如果用户已经点赞返回 true，否则返回 false
     */
    @Select("SELECT COUNT(*) > 0 FROM user_vote_answer WHERE user_id = #{userId} AND answer_id = #{answerId}")
    Boolean hasUserVoted(@Param("userId") Integer userId, @Param("answerId") Integer answerId);
}