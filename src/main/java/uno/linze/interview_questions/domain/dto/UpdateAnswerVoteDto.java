package uno.linze.interview_questions.domain.dto;

import lombok.Data;

@Data
public class UpdateAnswerVoteDto {
    private String username;
    private Integer answerId;
    private Integer method; // 1表示点赞，-1表示取消点赞
}
