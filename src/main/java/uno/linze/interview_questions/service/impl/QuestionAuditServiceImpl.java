package uno.linze.interview_questions.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import uno.linze.interview_questions.domain.QuestionAudit;
import uno.linze.interview_questions.service.QuestionAuditService;
import uno.linze.interview_questions.mapper.QuestionAuditMapper;
import org.springframework.stereotype.Service;

/**
* @author wangy
* @description 针对表【question_audit(问题审核表)】的数据库操作Service实现
* @createDate 2025-09-24 11:10:35
*/
@Service
public class QuestionAuditServiceImpl extends ServiceImpl<QuestionAuditMapper, QuestionAudit>
    implements QuestionAuditService{

}




