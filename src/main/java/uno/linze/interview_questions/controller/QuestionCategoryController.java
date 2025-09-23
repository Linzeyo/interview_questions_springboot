package uno.linze.interview_questions.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import uno.linze.interview_questions.mapper.QuestionCategoryMapper;

@RestController
public class QuestionCategoryController {
    @Autowired
    QuestionCategoryMapper questionCategoryMapper;

    @GetMapping("/categories")
    public Object getAllCategories() {
        return questionCategoryMapper.selectList(null);
    }
}
