package com.astock.infrastructure.engine;

import com.astock.common.exception.BusinessException;
import com.astock.infrastructure.rule.RuleVersionMapper;
import org.springframework.stereotype.Service;

@Service
public class RuleVersionGuardService {
    private final RuleVersionMapper ruleVersionMapper;

    public RuleVersionGuardService(RuleVersionMapper ruleVersionMapper) {
        this.ruleVersionMapper = ruleVersionMapper;
    }

    public Long resolveRuleVersionId(String ruleCode, Long requestedRuleVersionId) {
        if (requestedRuleVersionId != null) {
            if (ruleVersionMapper.countById(requestedRuleVersionId) <= 0) {
                throw new BusinessException("RULE_VERSION_MISSING", "规则版本不存在：" + requestedRuleVersionId);
            }
            return requestedRuleVersionId;
        }
        Long active = ruleVersionMapper.selectActiveVersionId(ruleCode);
        if (active == null) {
            throw new BusinessException("RULE_VERSION_MISSING", "未找到启用规则版本：" + ruleCode);
        }
        return active;
    }
}
