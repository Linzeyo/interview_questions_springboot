package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_questions.domain.UserVoteComment;
import uno.linze.interview_questions.service.UserVoteCommentService;
import uno.linze.interview_questions.mapper.UserVoteCommentMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【user_vote_comment(用户对评论的点赞记录表)】的数据库操作Service实现
* @createDate 2025-09-24 11:10:35
*/
@Service
public class UserVoteCommentServiceImpl extends ServiceImpl<UserVoteCommentMapper, UserVoteComment>
    implements UserVoteCommentService{

}




