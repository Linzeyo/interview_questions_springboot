package uno.linze.interview_questions.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import uno.linze.interview_questions.domain.QuestionCategory;
import uno.linze.interview_questions.mapper.QuestionCategoryMapper;

import java.util.List;

@RestController
public class QuestionCategoryController {
    @Autowired
    QuestionCategoryMapper questionCategoryMapper;

    @GetMapping("/categories")
    public ResponseEntity<List<QuestionCategory>> getAllCategories() {
        return ResponseEntity.ok(questionCategoryMapper.selectList(null)) ;
    }
}
