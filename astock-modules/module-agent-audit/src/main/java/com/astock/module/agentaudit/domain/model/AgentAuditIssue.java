package com.astock.module.agentaudit.domain.model;

public class AgentAuditIssue {
    private String issueCode;
    private String issueName;
    private String issueLevel;
    private String issueType;
    private String moduleName;
    private String filePath;
    private Integer lineNo;
    private String evidenceText;
    private String fixSuggestion;
    private Boolean releaseBlocker;

    public String getIssueCode() { return issueCode; }
    public void setIssueCode(String issueCode) { this.issueCode = issueCode; }
    public String getIssueName() { return issueName; }
    public void setIssueName(String issueName) { this.issueName = issueName; }
    public String getIssueLevel() { return issueLevel; }
    public void setIssueLevel(String issueLevel) { this.issueLevel = issueLevel; }
    public String getIssueType() { return issueType; }
    public void setIssueType(String issueType) { this.issueType = issueType; }
    public String getModuleName() { return moduleName; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }
    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
    public Integer getLineNo() { return lineNo; }
    public void setLineNo(Integer lineNo) { this.lineNo = lineNo; }
    public String getEvidenceText() { return evidenceText; }
    public void setEvidenceText(String evidenceText) { this.evidenceText = evidenceText; }
    public String getFixSuggestion() { return fixSuggestion; }
    public void setFixSuggestion(String fixSuggestion) { this.fixSuggestion = fixSuggestion; }
    public Boolean getReleaseBlocker() { return releaseBlocker; }
    public void setReleaseBlocker(Boolean releaseBlocker) { this.releaseBlocker = releaseBlocker; }
}
