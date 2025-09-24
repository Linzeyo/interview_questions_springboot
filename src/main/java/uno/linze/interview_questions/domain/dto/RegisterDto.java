package uno.linze.interview_questions.domain.dto;

import lombok.Data;

@Data
public class RegisterDto {
    private String username;
    private String password;
    private String nickname;
    private String email;
    private String varificationCode;
}
