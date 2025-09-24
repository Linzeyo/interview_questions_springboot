package uno.linze.interview_questions.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import uno.linze.interview_questions.domain.dto.UpdateAnswerVoteDto;
import uno.linze.interview_questions.mapper.AnswerMapper;
import uno.linze.interview_questions.service.impl.AnswerServiceImpl;

@RestController
public class AnswerController {
    @Autowired
    AnswerMapper answerMapper;
    @Autowired
    AnswerServiceImpl answerServiceImpl;
    @PostMapping("/answers")
    public Object answers(int questionId) {
        return answerMapper.selectAnswersByQuestionIdOrderByVote(questionId);
    }

    @PostMapping("updateUserVoteAnswer")
    public ResponseEntity<String> userVoteAnswer(@RequestBody UpdateAnswerVoteDto updateAnswerVoteDto) {
        return answerServiceImpl.updateAnswerVote(updateAnswerVoteDto);
    }
}
