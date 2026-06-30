package com.astock.infrastructure.rule;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface RuleVersionMapper {
    @Select("select count(1) from rule_version where id = #{ruleVersionId} and is_deleted = 0")
    int countById(Long ruleVersionId);

    @Select("select id from rule_version where rule_code = #{ruleCode} and active = 1 and is_deleted = 0 limit 1")
    Long selectActiveVersionId(String ruleCode);
}
