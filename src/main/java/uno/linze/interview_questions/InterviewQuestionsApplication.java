package uno.linze.interview_questions;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@MapperScan("uno.linze.interview_questions.mapper")
@SpringBootApplication
public class InterviewQuestionsApplication {

    public static void main(String[] args) {
        SpringApplication.run(InterviewQuestionsApplication.class, args);
    }

}
