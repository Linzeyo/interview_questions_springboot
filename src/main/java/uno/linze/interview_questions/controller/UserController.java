package uno.linze.interview_questions.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import uno.linze.interview_questions.domain.dto.LoginDto;
import uno.linze.interview_questions.domain.dto.RegisterDto;
import uno.linze.interview_questions.service.impl.UserServiceImpl;

@RestController
public class UserController {
    @Autowired
    UserServiceImpl userServiceImpl;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto) {
        return switch(loginDto.getMethod())
        {
            case 0 -> userServiceImpl.loginByUsername(loginDto);
            case 1 -> userServiceImpl.loginByEmail(loginDto);
            default -> ResponseEntity.status(400).body("不支持的登录方式");
        };
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterDto registerDto) {
        return userServiceImpl.register(registerDto);
    }

    @PostMapping("/varificationCode")
    public ResponseEntity<String> varificationCode(@RequestBody String email) {
        return  userServiceImpl.varificationCode(email);
    }

}
