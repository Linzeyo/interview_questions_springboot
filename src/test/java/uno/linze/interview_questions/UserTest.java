package uno.linze.interview_questions;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import uno.linze.interview_questions.domain.User;
import uno.linze.interview_questions.mapper.UserMapper;
import uno.linze.interview_questions.util.JwtUtil;

@SpringBootTest

public class UserTest {

    @Autowired
    UserMapper userMapper;
    @Test
    void test() {
        User u=  userMapper.getByUsername("admin");
        System.out.println(u);
    }
    @Test
    void test1() {
        User u=userMapper.getByNickname("root");
        System.out.println(u);
    }
    @Test
    void test2() {
        String username = "testUser";
        String token = JwtUtil.generateToken(username);
        System.out.println("Generated token: " + token);
        System.out.println(JwtUtil.validateToken(token,username));
    }
    @Test
    void test3() {
        System.out.println(JwtUtil.validateToken("eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0ZXN0VXNlciIsImlhdCI6MTc1ODY4NjUwNywiZXhwIjoxNzU4NzcyOTA3fQ.YAyVgqxyHCXjTBWkb9kMvapyWIvyrltbJrefuisOsVw","admin"));
    }
}
