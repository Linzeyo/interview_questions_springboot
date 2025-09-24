package uno.linze.interview_questions.service;

import org.springframework.http.ResponseEntity;
import uno.linze.interview_questions.domain.Answer;
import com.baomidou.mybatisplus.extension.service.IService;
import uno.linze.interview_questions.domain.dto.UpdateAnswerVoteDto;

/**
* @author wangy
* @description 针对表【answer】的数据库操作Service
* @createDate 2025-09-23 14:15:52
*/
public interface AnswerService extends IService<Answer> {
    public ResponseEntity<String> updateAnswerVote(UpdateAnswerVoteDto updateAnswerVoteDto);

}
