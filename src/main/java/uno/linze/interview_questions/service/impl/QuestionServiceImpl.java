package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_questions.domain.Question;
import uno.linze.interview_questions.service.QuestionService;
import uno.linze.interview_questions.mapper.QuestionMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【question】的数据库操作Service实现
* @createDate 2025-09-23 14:15:52
*/
@Service
public class QuestionServiceImpl extends ServiceImpl<QuestionMapper, Question>
    implements QuestionService{

}




