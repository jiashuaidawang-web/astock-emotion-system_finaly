package com.astock.module.rule.api.vo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class RuleVersionManagePageVO {
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private RuleVersionOverviewVO overview;
    private List<RuleDefinitionVO> ruleDefinitions;
    private List<RuleVersionVO> versions;
    private List<RuleVersionVO> activeVersions;
    private List<RulePublishCheckVO> publishChecks;
    private List<RuleBacktestCheckVO> backtestChecks;
    private List<RuleVersionAuditLogVO> auditLogs;
    private List<RuleVersionCompareVO> compareResults;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public RuleVersionOverviewVO getOverview() { return overview; }
    public void setOverview(RuleVersionOverviewVO overview) { this.overview = overview; }


    public List<RuleDefinitionVO> getRuleDefinitions() { return ruleDefinitions; }
    public void setRuleDefinitions(List<RuleDefinitionVO> ruleDefinitions) { this.ruleDefinitions = ruleDefinitions; }


    public List<RuleVersionVO> getVersions() { return versions; }
    public void setVersions(List<RuleVersionVO> versions) { this.versions = versions; }


    public List<RuleVersionVO> getActiveVersions() { return activeVersions; }
    public void setActiveVersions(List<RuleVersionVO> activeVersions) { this.activeVersions = activeVersions; }


    public List<RulePublishCheckVO> getPublishChecks() { return publishChecks; }
    public void setPublishChecks(List<RulePublishCheckVO> publishChecks) { this.publishChecks = publishChecks; }


    public List<RuleBacktestCheckVO> getBacktestChecks() { return backtestChecks; }
    public void setBacktestChecks(List<RuleBacktestCheckVO> backtestChecks) { this.backtestChecks = backtestChecks; }


    public List<RuleVersionAuditLogVO> getAuditLogs() { return auditLogs; }
    public void setAuditLogs(List<RuleVersionAuditLogVO> auditLogs) { this.auditLogs = auditLogs; }


    public List<RuleVersionCompareVO> getCompareResults() { return compareResults; }
    public void setCompareResults(List<RuleVersionCompareVO> compareResults) { this.compareResults = compareResults; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class RuleVersionOverviewVO {
        private Integer ruleCount;
        private Integer versionCount;
        private Integer draftCount;
        private Integer publishedCount;
        private Integer activeCount;
        private Integer publishBlockedCount;
        private String overviewText;

        public Integer getRuleCount() { return ruleCount; }
        public void setRuleCount(Integer ruleCount) { this.ruleCount = ruleCount; }


        public Integer getVersionCount() { return versionCount; }
        public void setVersionCount(Integer versionCount) { this.versionCount = versionCount; }


        public Integer getDraftCount() { return draftCount; }
        public void setDraftCount(Integer draftCount) { this.draftCount = draftCount; }


        public Integer getPublishedCount() { return publishedCount; }
        public void setPublishedCount(Integer publishedCount) { this.publishedCount = publishedCount; }


        public Integer getActiveCount() { return activeCount; }
        public void setActiveCount(Integer activeCount) { this.activeCount = activeCount; }


        public Integer getPublishBlockedCount() { return publishBlockedCount; }
        public void setPublishBlockedCount(Integer publishBlockedCount) { this.publishBlockedCount = publishBlockedCount; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class RuleDefinitionVO {
        private Long ruleId;
        private String ruleCode;
        private String ruleName;
        private String ruleType;
        private Boolean enabled;
        private Boolean backtestRequired;
        private Boolean agentAuditRequired;

        public Long getRuleId() { return ruleId; }
        public void setRuleId(Long ruleId) { this.ruleId = ruleId; }


        public String getRuleCode() { return ruleCode; }
        public void setRuleCode(String ruleCode) { this.ruleCode = ruleCode; }


        public String getRuleName() { return ruleName; }
        public void setRuleName(String ruleName) { this.ruleName = ruleName; }


        public String getRuleType() { return ruleType; }
        public void setRuleType(String ruleType) { this.ruleType = ruleType; }


        public Boolean getEnabled() { return enabled; }
        public void setEnabled(Boolean enabled) { this.enabled = enabled; }


        public Boolean getBacktestRequired() { return backtestRequired; }
        public void setBacktestRequired(Boolean backtestRequired) { this.backtestRequired = backtestRequired; }


        public Boolean getAgentAuditRequired() { return agentAuditRequired; }
        public void setAgentAuditRequired(Boolean agentAuditRequired) { this.agentAuditRequired = agentAuditRequired; }

    }


    public static class RuleVersionVO {
        private Long versionId;
        private String ruleCode;
        private String versionNo;
        private String versionName;
        private String versionStatus;
        private Boolean active;
        private Boolean backtestCheckPassed;
        private Boolean publishCheckPassed;
        private Boolean agentAuditPassed;
        private String versionDescription;

        public Long getVersionId() { return versionId; }
        public void setVersionId(Long versionId) { this.versionId = versionId; }


        public String getRuleCode() { return ruleCode; }
        public void setRuleCode(String ruleCode) { this.ruleCode = ruleCode; }


        public String getVersionNo() { return versionNo; }
        public void setVersionNo(String versionNo) { this.versionNo = versionNo; }


        public String getVersionName() { return versionName; }
        public void setVersionName(String versionName) { this.versionName = versionName; }


        public String getVersionStatus() { return versionStatus; }
        public void setVersionStatus(String versionStatus) { this.versionStatus = versionStatus; }


        public Boolean getActive() { return active; }
        public void setActive(Boolean active) { this.active = active; }


        public Boolean getBacktestCheckPassed() { return backtestCheckPassed; }
        public void setBacktestCheckPassed(Boolean backtestCheckPassed) { this.backtestCheckPassed = backtestCheckPassed; }


        public Boolean getPublishCheckPassed() { return publishCheckPassed; }
        public void setPublishCheckPassed(Boolean publishCheckPassed) { this.publishCheckPassed = publishCheckPassed; }


        public Boolean getAgentAuditPassed() { return agentAuditPassed; }
        public void setAgentAuditPassed(Boolean agentAuditPassed) { this.agentAuditPassed = agentAuditPassed; }


        public String getVersionDescription() { return versionDescription; }
        public void setVersionDescription(String versionDescription) { this.versionDescription = versionDescription; }

    }


    public static class RulePublishCheckVO {
        private Long versionId;
        private String checkCode;
        private String checkName;
        private Boolean passed;
        private Boolean blockPublish;
        private String failedReason;
        private String fixSuggestion;

        public Long getVersionId() { return versionId; }
        public void setVersionId(Long versionId) { this.versionId = versionId; }


        public String getCheckCode() { return checkCode; }
        public void setCheckCode(String checkCode) { this.checkCode = checkCode; }


        public String getCheckName() { return checkName; }
        public void setCheckName(String checkName) { this.checkName = checkName; }


        public Boolean getPassed() { return passed; }
        public void setPassed(Boolean passed) { this.passed = passed; }


        public Boolean getBlockPublish() { return blockPublish; }
        public void setBlockPublish(Boolean blockPublish) { this.blockPublish = blockPublish; }


        public String getFailedReason() { return failedReason; }
        public void setFailedReason(String failedReason) { this.failedReason = failedReason; }


        public String getFixSuggestion() { return fixSuggestion; }
        public void setFixSuggestion(String fixSuggestion) { this.fixSuggestion = fixSuggestion; }

    }


    public static class RuleBacktestCheckVO {
        private Long versionId;
        private Boolean backtestPassed;
        private Long latestReportId;
        private String checkText;

        public Long getVersionId() { return versionId; }
        public void setVersionId(Long versionId) { this.versionId = versionId; }


        public Boolean getBacktestPassed() { return backtestPassed; }
        public void setBacktestPassed(Boolean backtestPassed) { this.backtestPassed = backtestPassed; }


        public Long getLatestReportId() { return latestReportId; }
        public void setLatestReportId(Long latestReportId) { this.latestReportId = latestReportId; }


        public String getCheckText() { return checkText; }
        public void setCheckText(String checkText) { this.checkText = checkText; }

    }


    public static class RuleVersionAuditLogVO {
        private Long versionId;
        private String operationType;
        private String operator;
        private LocalDateTime operatedAt;
        private String operationRemark;

        public Long getVersionId() { return versionId; }
        public void setVersionId(Long versionId) { this.versionId = versionId; }


        public String getOperationType() { return operationType; }
        public void setOperationType(String operationType) { this.operationType = operationType; }


        public String getOperator() { return operator; }
        public void setOperator(String operator) { this.operator = operator; }


        public LocalDateTime getOperatedAt() { return operatedAt; }
        public void setOperatedAt(LocalDateTime operatedAt) { this.operatedAt = operatedAt; }


        public String getOperationRemark() { return operationRemark; }
        public void setOperationRemark(String operationRemark) { this.operationRemark = operationRemark; }

    }


    public static class RuleVersionCompareVO {
        private Long baseVersionId;
        private Long compareVersionId;
        private String diffText;
        private String riskText;

        public Long getBaseVersionId() { return baseVersionId; }
        public void setBaseVersionId(Long baseVersionId) { this.baseVersionId = baseVersionId; }


        public Long getCompareVersionId() { return compareVersionId; }
        public void setCompareVersionId(Long compareVersionId) { this.compareVersionId = compareVersionId; }


        public String getDiffText() { return diffText; }
        public void setDiffText(String diffText) { this.diffText = diffText; }


        public String getRiskText() { return riskText; }
        public void setRiskText(String riskText) { this.riskText = riskText; }

    }

}
