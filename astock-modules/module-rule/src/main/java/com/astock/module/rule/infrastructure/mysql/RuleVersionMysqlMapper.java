package com.astock.module.rule.infrastructure.mysql;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Map;

@Mapper
public interface RuleVersionMysqlMapper {
    @Select("select * from rule_version where is_deleted = 0 order by updated_at desc limit 20")
    List<Map<String, Object>> selectRecentRuleVersions();
}
