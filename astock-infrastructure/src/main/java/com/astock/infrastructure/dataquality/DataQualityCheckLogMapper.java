package com.astock.infrastructure.dataquality;

import com.astock.common.data.DataQualityCheckVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.time.LocalDate;
import java.util.List;

@Mapper
public interface DataQualityCheckLogMapper {
    @Select("select trade_date as tradeDate, data_domain as dataDomain, data_domain as dataDomainName, check_status as checkStatus, critical, expected_count as expectedCount, actual_count as actualCount, missing_count as missingCount, completeness_ratio as completenessRatio, check_text as checkText from data_quality_check_log where trade_date = #{tradeDate} and is_deleted = 0 order by critical desc, data_domain asc")
    List<DataQualityCheckVO> selectByTradeDate(LocalDate tradeDate);
}
