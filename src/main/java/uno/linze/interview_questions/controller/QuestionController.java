package uno.linze.interview_questions.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import uno.linze.interview_questions.domain.Question;
import uno.linze.interview_questions.mapper.QuestionMapper;

@RestController
public class QuestionController {
    @Autowired
    QuestionMapper questionMapper;

    @PostMapping("/questions")
    public Object questions(@RequestParam int categoryId) {
        return questionMapper.selectQuestionsByCategory(categoryId);
    }
    @GetMapping("/incrementQuestionViewCount")
    public void incrementQuestionViewCount(@RequestParam int questionId) {
        questionMapper.incrementViewNum(questionId);
    }

}
