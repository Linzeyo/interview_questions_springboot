package uno.linze.interview_questions.domain;

import lombok.Data;

/**
 * 用户表
 * @TableName user
 */
@Data
public class User {
    /**
     * 用户ID，主键，自增
     */
    private Integer id;

    /**
     * 用户名，唯一
     */
    private String username;

    /**
     * 加密后的密码
     */
    private String password;

    /**
     * 用户昵称
     */
    private String nickname;

    /**
     * 电子邮件，唯一
     */
    private String email;
}