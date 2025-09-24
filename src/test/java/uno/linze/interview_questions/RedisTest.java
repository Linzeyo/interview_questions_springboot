package uno.linze.interview_questions;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import uno.linze.interview_questions.config.JsonRedisTemplate;

@SpringBootTest
public class RedisTest {
    @Autowired
    private JsonRedisTemplate jsonRedisTemplate;
    @Test
    void test() {
        jsonRedisTemplate.opsForValue().set("key1","value1");
        String value= (String) jsonRedisTemplate.opsForValue().get("key1");
        System.out.println(value);
    }
}
