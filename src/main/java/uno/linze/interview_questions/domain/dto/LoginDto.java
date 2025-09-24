package uno.linze.interview_questions.domain.dto;

import lombok.Data;

@Data
public class LoginDto {
    private String usernameOrEmail;
    private String password;
    // 0表示用户名，1表示邮箱
    private int method;
}
