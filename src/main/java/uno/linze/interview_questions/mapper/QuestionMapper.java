package uno.linze.interview_questions.mapper;

import org.apache.ibatis.annotations.Select;
import uno.linze.interview_questions.domain.Answer;
import uno.linze.interview_questions.domain.Question;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author wangy
* @description 针对表【question】的数据库操作Mapper
* @createDate 2025-09-23 14:15:52
* @Entity generator.domain.Question
*/
public interface QuestionMapper extends BaseMapper<Question> {
    @Select("select * from question where difficulty=#{difficulty}")
    List<Question> selectByDifficultyList(int difficulty);


    List<Answer> selectAnswersByQuestionId(int questionId);

    Question getQuestionById(int questionId);

}




