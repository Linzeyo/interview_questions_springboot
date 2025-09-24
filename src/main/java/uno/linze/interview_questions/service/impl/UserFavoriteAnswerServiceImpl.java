package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_questions.domain.UserFavoriteAnswer;
import uno.linze.interview_questions.service.UserFavoriteAnswerService;
import uno.linze.interview_questions.mapper.UserFavoriteAnswerMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_favorite_answer(用户答案收藏表)】的数据库操作Service实现
* @createDate 2025-09-24 11:10:35
*/
@Service
public class UserFavoriteAnswerServiceImpl extends ServiceImpl<UserFavoriteAnswerMapper, UserFavoriteAnswer>
    implements UserFavoriteAnswerService{

}




