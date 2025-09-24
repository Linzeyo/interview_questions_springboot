package uno.linze.interview_questions.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import uno.linze.interview_questions.domain.User;

/**
* @author wangy
* @description 针对表【user(用户表)】的数据库操作Mapper
* @createDate 2025-09-24 11:10:35
* @Entity generator.domain.User
*/
public interface UserMapper extends BaseMapper<User> {
    @Select("select * from user where username = #{username}")
    User getByUsername(String username);
    @Select("select * from user where email = #{email}")
    User getByEmail(String email);
    @Select("select * from user where nickname = #{nickname}")
    User getByNickname(String nickname);
    @Insert("insert into user(username, password, nickname,email) values(#{username}, #{password}, #{nickname},#{email})")
    void Insert(User user);
    @Update("update user set nickname = #{nickname} where username = #{username}")
    void UpdateNicknameByUserName(String username, String nickname);

    @Update("update user set password = #{password} where username = #{username}")
    void UpdatePasswordByUserName(String username, String password);

    @Delete("delete from user where username = #{username}")
    void DeleteByUsername(String username);

}




