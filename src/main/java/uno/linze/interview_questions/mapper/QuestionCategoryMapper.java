package uno.linze.interview_questions.mapper;

import uno.linze.interview_questions.domain.QuestionCategory;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.Optional;

/**
 * @author wangy
 * @description 针对表【question_category】的数据库操作Mapper
 * @createDate 2025-09-23 14:15:52
 * @Entity generator.domain.QuestionCategory
 */
public interface QuestionCategoryMapper extends BaseMapper<QuestionCategory> {

    /**
     * 根据分类名称查询分类ID。
     * * @param categoryName 分类名称，如"后端"
     * @return 匹配的分类对象，使用 Optional 避免空指针异常
     */
    @Select("SELECT * FROM question_category WHERE category_name = #{categoryName}")
    Optional<QuestionCategory> selectByCategoryName(@Param("categoryName") String categoryName);

    /**
     * 检查分类名称是否已存在。
     * * @param categoryName 分类名称
     * @return 如果存在返回 true，否则返回 false
     */
    @Select("SELECT count(*) > 0 FROM question_category WHERE category_name = #{categoryName}")
    boolean existsByCategoryName(@Param("categoryName") String categoryName);
}