package com.astock.infrastructure.dataquality;

import com.astock.common.data.DataQualityCheckVO;
import com.astock.common.data.PageDataQualityVO;
import com.astock.common.data.RequiredSnapshot;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class DataQualityQueryServiceImpl implements DataQualityQueryService {
    private final SnapshotExistenceRepository snapshotExistenceRepository;
    private final DataQualityCheckLogMapper dataQualityCheckLogMapper;

    public DataQualityQueryServiceImpl(SnapshotExistenceRepository snapshotExistenceRepository,
                                       DataQualityCheckLogMapper dataQualityCheckLogMapper) {
        this.snapshotExistenceRepository = snapshotExistenceRepository;
        this.dataQualityCheckLogMapper = dataQualityCheckLogMapper;
    }

    @Override
    public PageDataQualityVO checkPage(String pageCode, LocalDate tradeDate, String marketScope, List<RequiredSnapshot> requiredSnapshots) {
        PageDataQualityVO page = new PageDataQualityVO();
        page.setPageCode(pageCode);
        page.setTradeDate(tradeDate);

        List<DataQualityCheckVO> checks = new ArrayList<>();
        boolean complete = true;

        for (RequiredSnapshot snapshot : requiredSnapshots) {
            long count = snapshotExistenceRepository.countByTradeDate(snapshot.getTableName(), tradeDate, marketScope);
            DataQualityCheckVO check = new DataQualityCheckVO();
            check.setTradeDate(tradeDate);
            check.setDataDomain(snapshot.getDataDomain());
            check.setDataDomainName(snapshot.getDataDomain());
            check.setCheckStatus(count > 0 ? "PASSED" : "MISSING");
            check.setCritical(snapshot.isCritical());
            check.setExpectedCount(1);
            check.setActualCount((int) Math.min(count, Integer.MAX_VALUE));
            check.setMissingCount(count > 0 ? 0 : 1);
            check.setCompletenessRatio(count > 0 ? BigDecimal.ONE : BigDecimal.ZERO);
            check.setImpactPage(snapshot.isCritical() && count == 0);
            check.setCheckText(count > 0 ? "快照已生成：" + snapshot.getTableName() : "快照缺失：" + snapshot.getTableName());
            checks.add(check);
            if (snapshot.isCritical() && count == 0) {
                complete = false;
            }
        }

        page.setChecks(checks);
        page.setDataComplete(complete);
        page.setDataStatusText(complete ? "页面关键快照完整" : "页面关键快照缺失，禁止返回完整可信结论");
        return page;
    }

    @Override
    public List<DataQualityCheckVO> queryPersistedChecks(LocalDate tradeDate) {
        return dataQualityCheckLogMapper.selectByTradeDate(tradeDate);
    }
}
