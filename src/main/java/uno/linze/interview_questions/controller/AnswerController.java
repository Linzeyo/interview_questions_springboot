package uno.linze.interview_questions.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import uno.linze.interview_questions.mapper.AnswerMapper;

@RestController
public class AnswerController {
    @Autowired
    AnswerMapper answerMapper;
    @PostMapping("/answers")
    public Object answers(int questionId) {
        return answerMapper.selectAnswersByQuestionIdOrderByVote(questionId);
    }
}
