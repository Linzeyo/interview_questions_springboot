package uno.linze.interview_questions.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import uno.linze.interview_questions.domain.User;
import uno.linze.interview_questions.domain.dto.CommonData;
import uno.linze.interview_questions.domain.dto.LoginDto;
import uno.linze.interview_questions.domain.dto.RegisterDto;
import uno.linze.interview_questions.mapper.UserMapper;
import uno.linze.interview_questions.service.UserService;
import uno.linze.interview_questions.util.EmailService;
import uno.linze.interview_questions.util.JwtUtil;
import uno.linze.interview_questions.util.VerificationCodeService;

/**
* @author wangy
* @description 针对表【user(用户表)】的数据库操作Service实现
* @createDate 2025-09-24 11:10:35
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private EmailService emailService;
    @Autowired
    private VerificationCodeService verificationCodeService;
    @Override
    public ResponseEntity<CommonData> register(RegisterDto user) {
        if (userMapper.getByUsername(user.getUsername()) != null) {
            return ResponseEntity.status(400).body(new CommonData("用户名已存在") );
        }
        // 对密码进行加密
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User Ruser = new User();
        Ruser.setUsername(user.getUsername());
        Ruser.setNickname(user.getNickname());
        Ruser.setEmail(user.getEmail());
        Ruser.setPassword(user.getPassword());
        userMapper.insert(Ruser);
        return ResponseEntity.ok(new CommonData("注册成功"));
    }

    @Override
    public ResponseEntity<CommonData> loginByUsername(LoginDto user) {
        User existingUser = userMapper.getByUsername(user.getUsernameOrEmail());
        if (existingUser == null || !passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            return ResponseEntity.status(400).body(new CommonData("用户名或密码错误"));
        }
        return ResponseEntity.ok(new CommonData(JwtUtil.generateToken(user.getUsernameOrEmail())));
    }
    @Override
    public ResponseEntity<CommonData> loginByEmail(LoginDto user) {
        User existingUser = userMapper.getByEmail(user.getUsernameOrEmail());
        if (existingUser == null || !passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            return ResponseEntity.status(400).body(new CommonData("用户名或密码错误"));
        }
        return ResponseEntity.ok(new CommonData(JwtUtil.generateToken(userMapper.getByEmail(user.getUsernameOrEmail()).getUsername())));
    }

    @SneakyThrows
    @Override
    public ResponseEntity<CommonData> varificationCode(String email) {
        User existingUser = userMapper.getByEmail(email);
        String varificationCode=verificationCodeService.getVerificationCode(email);
        //判断varificationCode是否为空(hutool工具类(含空格也算空))
        if(StrUtil.hasBlank(varificationCode)&&existingUser == null)
        {
            verificationCodeService.saveVerificationCode(email);
            emailService.sendVerificationCodeEmail(email,verificationCodeService.getVerificationCode(email));
            return ResponseEntity.ok(new CommonData("验证码已发送"));
        }
        else if(existingUser == null)
        {
            return ResponseEntity.status(400).body(new CommonData("邮箱已被注册"));
        }
        else {
            emailService.sendVerificationCodeEmail(email,verificationCodeService.getVerificationCode(email));
            return ResponseEntity.ok(new CommonData("验证码已再次发送"));
        }

    }

}


