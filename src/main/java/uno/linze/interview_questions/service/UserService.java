package uno.linze.interview_questions.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.http.ResponseEntity;
import uno.linze.interview_questions.domain.User;
import uno.linze.interview_questions.domain.dto.CommonData;
import uno.linze.interview_questions.domain.dto.LoginDto;
import uno.linze.interview_questions.domain.dto.RegisterDto;

/**
* @author wangy
* @description 针对表【user(用户表)】的数据库操作Service
* @createDate 2025-09-24 11:10:35
*/
public interface UserService extends IService<User> {

    public ResponseEntity<CommonData> loginByUsername(LoginDto user);
    public ResponseEntity<CommonData> loginByEmail(LoginDto user);
    public ResponseEntity<CommonData> register(RegisterDto user);
    public ResponseEntity<CommonData> varificationCode(String email);


}
