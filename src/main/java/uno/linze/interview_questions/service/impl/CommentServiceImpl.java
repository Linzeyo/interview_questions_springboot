package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_questions.domain.Comment;
import uno.linze.interview_questions.service.CommentService;
import uno.linze.interview_questions.mapper.CommentMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【comment(评论表)】的数据库操作Service实现
* @createDate 2025-09-24 11:10:35
*/
@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment>
    implements CommentService{

}




