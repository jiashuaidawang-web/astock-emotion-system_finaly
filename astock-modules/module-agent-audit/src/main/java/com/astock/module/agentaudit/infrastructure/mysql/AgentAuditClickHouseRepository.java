package com.astock.module.agentaudit.infrastructure.mysql;

import com.astock.module.agentaudit.domain.repository.AgentAuditSnapshotRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Repository
public class AgentAuditClickHouseRepository implements AgentAuditSnapshotRepository {
    private final AgentAuditMysqlMapper mapper;

    public AgentAuditClickHouseRepository(AgentAuditMysqlMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public List<Map<String, Object>> selectPrimaryRows(LocalDate tradeDate, String marketScope, int limit) {
        return mapper.selectRecentRuleVersions();
    }
}
