package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_questions.domain.UserFavoriteQuestion;
import uno.linze.interview_questions.service.UserFavoriteQuestionService;
import uno.linze.interview_questions.mapper.UserFavoriteQuestionMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_favorite_question(用户问题收藏表)】的数据库操作Service实现
* @createDate 2025-09-24 11:10:35
*/
@Service
public class UserFavoriteQuestionServiceImpl extends ServiceImpl<UserFavoriteQuestionMapper, UserFavoriteQuestion>
    implements UserFavoriteQuestionService{

}




