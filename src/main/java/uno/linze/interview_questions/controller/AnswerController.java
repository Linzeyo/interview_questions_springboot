package uno.linze.interview_questions.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import uno.linze.interview_questions.domain.Answer;
import uno.linze.interview_questions.domain.dto.UpdateAnswerVoteDto;
import uno.linze.interview_questions.mapper.AnswerMapper;
import uno.linze.interview_questions.service.impl.AnswerServiceImpl;

import java.util.List;

@RestController
public class AnswerController {
    @Autowired
    AnswerMapper answerMapper;
    @Autowired
    AnswerServiceImpl answerServiceImpl;

    /*
    返回所有答案
     */
    @PostMapping("/answers")
    public ResponseEntity<List<Answer>> answers(int questionId) {
        return ResponseEntity.ok(answerMapper.selectAnswersByQuestionIdOrderByVote(questionId)) ;
    }
    /*
     * updateAnswerVoteDto.method
     * 1: 点赞
     * 2: 取消
     */
    @PostMapping("updateUserVoteAnswer")
    public ResponseEntity<String> updateUserVoteAnswer(@RequestBody UpdateAnswerVoteDto updateAnswerVoteDto) {
        return answerServiceImpl.updateAnswerVote(updateAnswerVoteDto);
    }

}
