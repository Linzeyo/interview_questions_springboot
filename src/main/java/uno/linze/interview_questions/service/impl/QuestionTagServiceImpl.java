package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_questions.domain.QuestionTag;
import uno.linze.interview_questions.service.QuestionTagService;
import uno.linze.interview_questions.mapper.QuestionTagMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【question_tag】的数据库操作Service实现
* @createDate 2025-09-23 14:15:52
*/
@Service
public class QuestionTagServiceImpl extends ServiceImpl<QuestionTagMapper, QuestionTag>
    implements QuestionTagService{

}




