package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import uno.linze.interview_questions.domain.Answer;
import uno.linze.interview_questions.domain.dto.CommonData;
import uno.linze.interview_questions.domain.dto.UpdateAnswerVoteDto;
import uno.linze.interview_questions.mapper.AnswerMapper;
import uno.linze.interview_questions.mapper.UserMapper;
import uno.linze.interview_questions.mapper.UserVoteAnswerMapper;
import uno.linze.interview_questions.service.AnswerService;
import uno.linze.interview_questions.util.JwtUtil;

/**
* @author wangy
* @description 针对表【answer】的数据库操作Service实现
* @createDate 2025-09-23 14:15:52
*/
@Service
public class AnswerServiceImpl extends ServiceImpl<AnswerMapper, Answer>
    implements AnswerService{
    @Autowired
    private AnswerMapper answerMapper;
    @Autowired
    private UserVoteAnswerMapper userVoteAnswerMapper;
    @Autowired
    private UserMapper userMapper;


    @Override
    public ResponseEntity<CommonData> updateAnswerVote(UpdateAnswerVoteDto updateAnswerVoteDto, String token) {

        switch (updateAnswerVoteDto.getMethod())
        {
            case 1:
                answerMapper.incrementAnswerVoteCount(updateAnswerVoteDto.getAnswerId());
                userVoteAnswerMapper.insertVoteRecord(userMapper.getByUsername(JwtUtil.getUsernameFromToken(token)).getId(), updateAnswerVoteDto.getAnswerId());
                return ResponseEntity.ok(new CommonData("点赞成功") );
            case -1:
                if(!userVoteAnswerMapper.hasUserVoted(userMapper.getByUsername(JwtUtil.getUsernameFromToken(token)).getId(),updateAnswerVoteDto.getAnswerId()))
                {
                    return  ResponseEntity.status(400).body(new CommonData("你还没有点赞，不能取消点赞"));
                }
                answerMapper.decrementAnswerVoteCount(updateAnswerVoteDto.getAnswerId());
                userVoteAnswerMapper.deleteVoteRecord(userMapper.getByUsername(JwtUtil.getUsernameFromToken(token)).getId(),updateAnswerVoteDto.getAnswerId());
                return ResponseEntity.ok(new CommonData("取消点赞成功"));
        }
        return null;


    }

}




