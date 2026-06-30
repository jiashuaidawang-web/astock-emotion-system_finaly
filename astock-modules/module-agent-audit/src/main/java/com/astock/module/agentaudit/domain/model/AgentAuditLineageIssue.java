package com.astock.module.agentaudit.domain.model;

public class AgentAuditLineageIssue {
    private String pageCode;
    private String voClassName;
    private String fieldName;
    private String sourceTable;
    private String sourceColumn;
    private String lineageStatus;
    private String issueLevel;
    private String evidenceText;

    public String getPageCode() { return pageCode; }
    public void setPageCode(String pageCode) { this.pageCode = pageCode; }
    public String getVoClassName() { return voClassName; }
    public void setVoClassName(String voClassName) { this.voClassName = voClassName; }
    public String getFieldName() { return fieldName; }
    public void setFieldName(String fieldName) { this.fieldName = fieldName; }
    public String getSourceTable() { return sourceTable; }
    public void setSourceTable(String sourceTable) { this.sourceTable = sourceTable; }
    public String getSourceColumn() { return sourceColumn; }
    public void setSourceColumn(String sourceColumn) { this.sourceColumn = sourceColumn; }
    public String getLineageStatus() { return lineageStatus; }
    public void setLineageStatus(String lineageStatus) { this.lineageStatus = lineageStatus; }
    public String getIssueLevel() { return issueLevel; }
    public void setIssueLevel(String issueLevel) { this.issueLevel = issueLevel; }
    public String getEvidenceText() { return evidenceText; }
    public void setEvidenceText(String evidenceText) { this.evidenceText = evidenceText; }
}
