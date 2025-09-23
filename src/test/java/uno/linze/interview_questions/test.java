package uno.linze.interview_questions;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import uno.linze.interview_questions.domain.Answer;
import uno.linze.interview_questions.domain.Question;
import uno.linze.interview_questions.mapper.QuestionMapper;
import uno.linze.interview_questions.service.QuestionService;
import uno.linze.interview_questions.service.impl.QuestionServiceImpl;

import java.util.List;

@SpringBootTest
public class test {
    @Autowired
    private QuestionMapper questionMapper;

    @Test
    public void test1() {

    }
    @Test
    public void test2() {
        List<Question> lq=questionMapper.selectByDifficultyList(1);
        lq.forEach(question ->  System.out.println(question.getTitle()));
    }
    @Test
    public void test3() {
//        List< Answer> la = questionMapper.selectAnswersByQuestionId(1);
//        la.forEach(answer ->  System.out.println(answer.getContent()));
        Question question=questionMapper.getQuestionById(1);
        System.out.println(question.getTitle());
    }
    @Test
    public void test4() {
        Answer a=questionMapper.selectAnswersByQuestionId(1).get(0);
        System.out.println(a.getContent());
    }
}
