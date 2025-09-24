package uno.linze.interview_questions;

import jakarta.mail.MessagingException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import uno.linze.interview_questions.util.EmailService;

@SpringBootTest
public class EmailTest {
    @Autowired
    EmailService emailService;
    @Test
    void test() {
        emailService.sendSimpleEmail("wangyisen0805@outlook.com","标题","内容");
    }
    @Test
    void test1() throws MessagingException {
        emailService.sendVerificationCodeEmail("wangyisen0805@outlook.com","123456");
    }
}
