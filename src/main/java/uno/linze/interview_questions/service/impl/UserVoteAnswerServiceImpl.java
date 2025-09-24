package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_questions.domain.UserVoteAnswer;
import uno.linze.interview_questions.service.UserVoteAnswerService;
import uno.linze.interview_questions.mapper.UserVoteAnswerMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_vote_answer(用户对答案的点赞记录表)】的数据库操作Service实现
* @createDate 2025-09-24 11:10:35
*/
@Service
public class UserVoteAnswerServiceImpl extends ServiceImpl<UserVoteAnswerMapper, UserVoteAnswer>
    implements UserVoteAnswerService{

}




