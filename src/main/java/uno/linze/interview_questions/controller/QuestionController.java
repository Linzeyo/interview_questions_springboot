package uno.linze.interview_questions.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uno.linze.interview_questions.domain.Question;
import uno.linze.interview_questions.domain.dto.CommonData;
import uno.linze.interview_questions.mapper.QuestionMapper;

import java.util.List;

@RestController
public class QuestionController {
    @Autowired
    QuestionMapper questionMapper;

    @PostMapping("/questions")
    public ResponseEntity<List<Question>> questions(@RequestParam int categoryId) {
        return ResponseEntity.ok(questionMapper.selectQuestionsByCategory(categoryId)) ;
    }
    @GetMapping("/incrementQuestionViewCount")
    public ResponseEntity<CommonData> incrementQuestionViewCount(@RequestParam int questionId) {
        questionMapper.incrementViewNum(questionId);
        return ResponseEntity.ok(new CommonData("success")) ;
    }
}
