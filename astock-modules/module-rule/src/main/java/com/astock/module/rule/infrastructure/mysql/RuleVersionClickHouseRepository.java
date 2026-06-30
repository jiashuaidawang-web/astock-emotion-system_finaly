package com.astock.module.rule.infrastructure.mysql;

import com.astock.module.rule.domain.repository.RuleVersionSnapshotRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Repository
public class RuleVersionClickHouseRepository implements RuleVersionSnapshotRepository {
    private final RuleVersionMysqlMapper mapper;

    public RuleVersionClickHouseRepository(RuleVersionMysqlMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public List<Map<String, Object>> selectPrimaryRows(LocalDate tradeDate, String marketScope, int limit) {
        return mapper.selectRecentRuleVersions();
    }
}
