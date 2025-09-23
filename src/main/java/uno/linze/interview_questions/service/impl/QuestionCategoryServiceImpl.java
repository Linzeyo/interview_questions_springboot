package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_questions.domain.QuestionCategory;
import uno.linze.interview_questions.service.QuestionCategoryService;
import uno.linze.interview_questions.mapper.QuestionCategoryMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【question_category】的数据库操作Service实现
* @createDate 2025-09-23 14:15:52
*/
@Service
public class QuestionCategoryServiceImpl extends ServiceImpl<QuestionCategoryMapper, QuestionCategory>
    implements QuestionCategoryService{

}




