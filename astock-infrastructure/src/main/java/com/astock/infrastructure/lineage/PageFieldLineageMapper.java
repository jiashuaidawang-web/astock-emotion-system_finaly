package com.astock.infrastructure.lineage;

import com.astock.common.lineage.PageFieldLineageVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface PageFieldLineageMapper {
    @Select("select page_code as pageCode, page_name as pageName, vo_class_name as voClassName, field_name as fieldName, field_comment as fieldComment, source_type as sourceType, source_table as sourceTable, source_column as sourceColumn, calculation_formula as calculationFormula, required, audit_passed as auditPassed from page_contract_field_lineage where page_code = #{pageCode} and is_deleted = 0 order by vo_class_name asc, id asc")
    List<PageFieldLineageVO> selectByPageCode(String pageCode);

    @Select("select page_code as pageCode, page_name as pageName, vo_class_name as voClassName, field_name as fieldName, field_comment as fieldComment, source_type as sourceType, source_table as sourceTable, source_column as sourceColumn, calculation_formula as calculationFormula, required, audit_passed as auditPassed from page_contract_field_lineage where page_code = #{pageCode} and vo_class_name = #{voClassName} and is_deleted = 0 order by id asc")
    List<PageFieldLineageVO> selectByVoClass(String pageCode, String voClassName);
}
