package com.astock.common.lineage;

public class PageFieldLineageVO {
    private String pageCode;
    private String pageName;
    private String voClassName;
    private String fieldName;
    private String fieldComment;
    private String sourceType;
    private String sourceTable;
    private String sourceColumn;
    private String calculationFormula;
    private Boolean required;
    private Boolean auditPassed;

    public String getPageCode() { return pageCode; }
    public void setPageCode(String pageCode) { this.pageCode = pageCode; }
    public String getPageName() { return pageName; }
    public void setPageName(String pageName) { this.pageName = pageName; }
    public String getVoClassName() { return voClassName; }
    public void setVoClassName(String voClassName) { this.voClassName = voClassName; }
    public String getFieldName() { return fieldName; }
    public void setFieldName(String fieldName) { this.fieldName = fieldName; }
    public String getFieldComment() { return fieldComment; }
    public void setFieldComment(String fieldComment) { this.fieldComment = fieldComment; }
    public String getSourceType() { return sourceType; }
    public void setSourceType(String sourceType) { this.sourceType = sourceType; }
    public String getSourceTable() { return sourceTable; }
    public void setSourceTable(String sourceTable) { this.sourceTable = sourceTable; }
    public String getSourceColumn() { return sourceColumn; }
    public void setSourceColumn(String sourceColumn) { this.sourceColumn = sourceColumn; }
    public String getCalculationFormula() { return calculationFormula; }
    public void setCalculationFormula(String calculationFormula) { this.calculationFormula = calculationFormula; }
    public Boolean getRequired() { return required; }
    public void setRequired(Boolean required) { this.required = required; }
    public Boolean getAuditPassed() { return auditPassed; }
    public void setAuditPassed(Boolean auditPassed) { this.auditPassed = auditPassed; }
}
