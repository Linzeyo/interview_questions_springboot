package uno.linze.interview_questions.domain.dto;

import lombok.Data;

@Data
public class CommonData {
    private String data;

    public CommonData(String s) {
        this.data = s;
    }
}
