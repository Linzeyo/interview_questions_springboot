package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_questions.domain.UserUnderstoodQuestion;
import uno.linze.interview_questions.service.UserUnderstoodQuestionService;
import uno.linze.interview_questions.mapper.UserUnderstoodQuestionMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_understood_question(用户已了解问题表)】的数据库操作Service实现
* @createDate 2025-09-24 11:10:35
*/
@Service
public class UserUnderstoodQuestionServiceImpl extends ServiceImpl<UserUnderstoodQuestionMapper, UserUnderstoodQuestion>
    implements UserUnderstoodQuestionService{

}




