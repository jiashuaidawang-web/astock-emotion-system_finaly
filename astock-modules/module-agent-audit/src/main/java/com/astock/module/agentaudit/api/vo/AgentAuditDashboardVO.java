package com.astock.module.agentaudit.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class AgentAuditDashboardVO {
    private LocalDate auditDate;
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private AgentAuditOverviewVO overview;
    private AgentAuditRuleVersionSummaryVO ruleVersionSummary;
    private List<AgentAuditTaskVO> recentAuditTasks;
    private List<PageAuditMatrixVO> pageAuditMatrix;
    private List<ModuleAuditStatVO> moduleAuditStats;
    private List<AgentAuditIssueVO> redLineIssues;
    private List<AgentAuditIssueVO> releaseBlockerIssues;
    private List<AgentAuditIssueVO> resolvedIssues;
    private List<AgentAuditRuleCoverageVO> ruleCoverages;
    private List<AgentReleaseGateCheckVO> releaseGateChecks;
    private List<AgentAuditFixSuggestionVO> fixSuggestions;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getAuditDate() { return auditDate; }
    public void setAuditDate(LocalDate auditDate) { this.auditDate = auditDate; }


    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public AgentAuditOverviewVO getOverview() { return overview; }
    public void setOverview(AgentAuditOverviewVO overview) { this.overview = overview; }


    public AgentAuditRuleVersionSummaryVO getRuleVersionSummary() { return ruleVersionSummary; }
    public void setRuleVersionSummary(AgentAuditRuleVersionSummaryVO ruleVersionSummary) { this.ruleVersionSummary = ruleVersionSummary; }


    public List<AgentAuditTaskVO> getRecentAuditTasks() { return recentAuditTasks; }
    public void setRecentAuditTasks(List<AgentAuditTaskVO> recentAuditTasks) { this.recentAuditTasks = recentAuditTasks; }


    public List<PageAuditMatrixVO> getPageAuditMatrix() { return pageAuditMatrix; }
    public void setPageAuditMatrix(List<PageAuditMatrixVO> pageAuditMatrix) { this.pageAuditMatrix = pageAuditMatrix; }


    public List<ModuleAuditStatVO> getModuleAuditStats() { return moduleAuditStats; }
    public void setModuleAuditStats(List<ModuleAuditStatVO> moduleAuditStats) { this.moduleAuditStats = moduleAuditStats; }


    public List<AgentAuditIssueVO> getRedLineIssues() { return redLineIssues; }
    public void setRedLineIssues(List<AgentAuditIssueVO> redLineIssues) { this.redLineIssues = redLineIssues; }


    public List<AgentAuditIssueVO> getReleaseBlockerIssues() { return releaseBlockerIssues; }
    public void setReleaseBlockerIssues(List<AgentAuditIssueVO> releaseBlockerIssues) { this.releaseBlockerIssues = releaseBlockerIssues; }


    public List<AgentAuditIssueVO> getResolvedIssues() { return resolvedIssues; }
    public void setResolvedIssues(List<AgentAuditIssueVO> resolvedIssues) { this.resolvedIssues = resolvedIssues; }


    public List<AgentAuditRuleCoverageVO> getRuleCoverages() { return ruleCoverages; }
    public void setRuleCoverages(List<AgentAuditRuleCoverageVO> ruleCoverages) { this.ruleCoverages = ruleCoverages; }


    public List<AgentReleaseGateCheckVO> getReleaseGateChecks() { return releaseGateChecks; }
    public void setReleaseGateChecks(List<AgentReleaseGateCheckVO> releaseGateChecks) { this.releaseGateChecks = releaseGateChecks; }


    public List<AgentAuditFixSuggestionVO> getFixSuggestions() { return fixSuggestions; }
    public void setFixSuggestions(List<AgentAuditFixSuggestionVO> fixSuggestions) { this.fixSuggestions = fixSuggestions; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class AgentAuditOverviewVO {
        private Integer totalAuditTaskCount;
        private Integer passedTaskCount;
        private Integer failedTaskCount;
        private Integer blockerIssueCount;
        private Integer fatalIssueCount;
        private Boolean releaseAllowed;
        private Boolean mergeAllowed;
        private BigDecimal auditPassRate;
        private String overviewText;

        public Integer getTotalAuditTaskCount() { return totalAuditTaskCount; }
        public void setTotalAuditTaskCount(Integer totalAuditTaskCount) { this.totalAuditTaskCount = totalAuditTaskCount; }


        public Integer getPassedTaskCount() { return passedTaskCount; }
        public void setPassedTaskCount(Integer passedTaskCount) { this.passedTaskCount = passedTaskCount; }


        public Integer getFailedTaskCount() { return failedTaskCount; }
        public void setFailedTaskCount(Integer failedTaskCount) { this.failedTaskCount = failedTaskCount; }


        public Integer getBlockerIssueCount() { return blockerIssueCount; }
        public void setBlockerIssueCount(Integer blockerIssueCount) { this.blockerIssueCount = blockerIssueCount; }


        public Integer getFatalIssueCount() { return fatalIssueCount; }
        public void setFatalIssueCount(Integer fatalIssueCount) { this.fatalIssueCount = fatalIssueCount; }


        public Boolean getReleaseAllowed() { return releaseAllowed; }
        public void setReleaseAllowed(Boolean releaseAllowed) { this.releaseAllowed = releaseAllowed; }


        public Boolean getMergeAllowed() { return mergeAllowed; }
        public void setMergeAllowed(Boolean mergeAllowed) { this.mergeAllowed = mergeAllowed; }


        public BigDecimal getAuditPassRate() { return auditPassRate; }
        public void setAuditPassRate(BigDecimal auditPassRate) { this.auditPassRate = auditPassRate; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class AgentAuditRuleVersionSummaryVO {
        private Long auditRuleVersionId;
        private String versionNo;
        private String versionName;
        private Boolean active;
        private Integer auditRuleCount;
        private Integer redLineRuleCount;
        private Boolean requireBacktestCheck;
        private Boolean requireFutureLeakageCheck;
        private Boolean requireTradingInstructionCheck;

        public Long getAuditRuleVersionId() { return auditRuleVersionId; }
        public void setAuditRuleVersionId(Long auditRuleVersionId) { this.auditRuleVersionId = auditRuleVersionId; }


        public String getVersionNo() { return versionNo; }
        public void setVersionNo(String versionNo) { this.versionNo = versionNo; }


        public String getVersionName() { return versionName; }
        public void setVersionName(String versionName) { this.versionName = versionName; }


        public Boolean getActive() { return active; }
        public void setActive(Boolean active) { this.active = active; }


        public Integer getAuditRuleCount() { return auditRuleCount; }
        public void setAuditRuleCount(Integer auditRuleCount) { this.auditRuleCount = auditRuleCount; }


        public Integer getRedLineRuleCount() { return redLineRuleCount; }
        public void setRedLineRuleCount(Integer redLineRuleCount) { this.redLineRuleCount = redLineRuleCount; }


        public Boolean getRequireBacktestCheck() { return requireBacktestCheck; }
        public void setRequireBacktestCheck(Boolean requireBacktestCheck) { this.requireBacktestCheck = requireBacktestCheck; }


        public Boolean getRequireFutureLeakageCheck() { return requireFutureLeakageCheck; }
        public void setRequireFutureLeakageCheck(Boolean requireFutureLeakageCheck) { this.requireFutureLeakageCheck = requireFutureLeakageCheck; }


        public Boolean getRequireTradingInstructionCheck() { return requireTradingInstructionCheck; }
        public void setRequireTradingInstructionCheck(Boolean requireTradingInstructionCheck) { this.requireTradingInstructionCheck = requireTradingInstructionCheck; }

    }


    public static class AgentAuditTaskVO {
        private Long auditTaskId;
        private String taskName;
        private String auditObjectType;
        private String auditObjectName;
        private String pageCode;
        private String moduleName;
        private String auditStatus;
        private Integer issueCount;
        private Integer blockerIssueCount;
        private Boolean mergeAllowed;
        private Boolean releaseAllowed;
        private String auditSummary;

        public Long getAuditTaskId() { return auditTaskId; }
        public void setAuditTaskId(Long auditTaskId) { this.auditTaskId = auditTaskId; }


        public String getTaskName() { return taskName; }
        public void setTaskName(String taskName) { this.taskName = taskName; }


        public String getAuditObjectType() { return auditObjectType; }
        public void setAuditObjectType(String auditObjectType) { this.auditObjectType = auditObjectType; }


        public String getAuditObjectName() { return auditObjectName; }
        public void setAuditObjectName(String auditObjectName) { this.auditObjectName = auditObjectName; }


        public String getPageCode() { return pageCode; }
        public void setPageCode(String pageCode) { this.pageCode = pageCode; }


        public String getModuleName() { return moduleName; }
        public void setModuleName(String moduleName) { this.moduleName = moduleName; }


        public String getAuditStatus() { return auditStatus; }
        public void setAuditStatus(String auditStatus) { this.auditStatus = auditStatus; }


        public Integer getIssueCount() { return issueCount; }
        public void setIssueCount(Integer issueCount) { this.issueCount = issueCount; }


        public Integer getBlockerIssueCount() { return blockerIssueCount; }
        public void setBlockerIssueCount(Integer blockerIssueCount) { this.blockerIssueCount = blockerIssueCount; }


        public Boolean getMergeAllowed() { return mergeAllowed; }
        public void setMergeAllowed(Boolean mergeAllowed) { this.mergeAllowed = mergeAllowed; }


        public Boolean getReleaseAllowed() { return releaseAllowed; }
        public void setReleaseAllowed(Boolean releaseAllowed) { this.releaseAllowed = releaseAllowed; }


        public String getAuditSummary() { return auditSummary; }
        public void setAuditSummary(String auditSummary) { this.auditSummary = auditSummary; }

    }


    public static class PageAuditMatrixVO {
        private String pageCode;
        private String pageName;
        private Boolean pageVoDefined;
        private Boolean apiContractDefined;
        private Boolean aggregatorDefined;
        private Boolean mysqlMappingDefined;
        private Boolean clickhouseMappingDefined;
        private Boolean auditPassed;
        private Integer blockerIssueCount;
        private String auditText;

        public String getPageCode() { return pageCode; }
        public void setPageCode(String pageCode) { this.pageCode = pageCode; }


        public String getPageName() { return pageName; }
        public void setPageName(String pageName) { this.pageName = pageName; }


        public Boolean getPageVoDefined() { return pageVoDefined; }
        public void setPageVoDefined(Boolean pageVoDefined) { this.pageVoDefined = pageVoDefined; }


        public Boolean getApiContractDefined() { return apiContractDefined; }
        public void setApiContractDefined(Boolean apiContractDefined) { this.apiContractDefined = apiContractDefined; }


        public Boolean getAggregatorDefined() { return aggregatorDefined; }
        public void setAggregatorDefined(Boolean aggregatorDefined) { this.aggregatorDefined = aggregatorDefined; }


        public Boolean getMysqlMappingDefined() { return mysqlMappingDefined; }
        public void setMysqlMappingDefined(Boolean mysqlMappingDefined) { this.mysqlMappingDefined = mysqlMappingDefined; }


        public Boolean getClickhouseMappingDefined() { return clickhouseMappingDefined; }
        public void setClickhouseMappingDefined(Boolean clickhouseMappingDefined) { this.clickhouseMappingDefined = clickhouseMappingDefined; }


        public Boolean getAuditPassed() { return auditPassed; }
        public void setAuditPassed(Boolean auditPassed) { this.auditPassed = auditPassed; }


        public Integer getBlockerIssueCount() { return blockerIssueCount; }
        public void setBlockerIssueCount(Integer blockerIssueCount) { this.blockerIssueCount = blockerIssueCount; }


        public String getAuditText() { return auditText; }
        public void setAuditText(String auditText) { this.auditText = auditText; }

    }


    public static class ModuleAuditStatVO {
        private String moduleName;
        private Integer auditTaskCount;
        private Integer issueCount;
        private Integer blockerIssueCount;
        private BigDecimal passRate;
        private Boolean releaseAllowed;
        private String moduleRiskText;

        public String getModuleName() { return moduleName; }
        public void setModuleName(String moduleName) { this.moduleName = moduleName; }


        public Integer getAuditTaskCount() { return auditTaskCount; }
        public void setAuditTaskCount(Integer auditTaskCount) { this.auditTaskCount = auditTaskCount; }


        public Integer getIssueCount() { return issueCount; }
        public void setIssueCount(Integer issueCount) { this.issueCount = issueCount; }


        public Integer getBlockerIssueCount() { return blockerIssueCount; }
        public void setBlockerIssueCount(Integer blockerIssueCount) { this.blockerIssueCount = blockerIssueCount; }


        public BigDecimal getPassRate() { return passRate; }
        public void setPassRate(BigDecimal passRate) { this.passRate = passRate; }


        public Boolean getReleaseAllowed() { return releaseAllowed; }
        public void setReleaseAllowed(Boolean releaseAllowed) { this.releaseAllowed = releaseAllowed; }


        public String getModuleRiskText() { return moduleRiskText; }
        public void setModuleRiskText(String moduleRiskText) { this.moduleRiskText = moduleRiskText; }

    }


    public static class AgentAuditIssueVO {
        private Long issueId;
        private Long auditTaskId;
        private String issueCode;
        private String issueName;
        private String issueType;
        private String issueLevel;
        private Boolean blockMerge;
        private Boolean blockRelease;
        private String filePath;
        private Integer startLine;
        private String issueDescription;
        private String fixSuggestion;
        private String issueStatus;

        public Long getIssueId() { return issueId; }
        public void setIssueId(Long issueId) { this.issueId = issueId; }


        public Long getAuditTaskId() { return auditTaskId; }
        public void setAuditTaskId(Long auditTaskId) { this.auditTaskId = auditTaskId; }


        public String getIssueCode() { return issueCode; }
        public void setIssueCode(String issueCode) { this.issueCode = issueCode; }


        public String getIssueName() { return issueName; }
        public void setIssueName(String issueName) { this.issueName = issueName; }


        public String getIssueType() { return issueType; }
        public void setIssueType(String issueType) { this.issueType = issueType; }


        public String getIssueLevel() { return issueLevel; }
        public void setIssueLevel(String issueLevel) { this.issueLevel = issueLevel; }


        public Boolean getBlockMerge() { return blockMerge; }
        public void setBlockMerge(Boolean blockMerge) { this.blockMerge = blockMerge; }


        public Boolean getBlockRelease() { return blockRelease; }
        public void setBlockRelease(Boolean blockRelease) { this.blockRelease = blockRelease; }


        public String getFilePath() { return filePath; }
        public void setFilePath(String filePath) { this.filePath = filePath; }


        public Integer getStartLine() { return startLine; }
        public void setStartLine(Integer startLine) { this.startLine = startLine; }


        public String getIssueDescription() { return issueDescription; }
        public void setIssueDescription(String issueDescription) { this.issueDescription = issueDescription; }


        public String getFixSuggestion() { return fixSuggestion; }
        public void setFixSuggestion(String fixSuggestion) { this.fixSuggestion = fixSuggestion; }


        public String getIssueStatus() { return issueStatus; }
        public void setIssueStatus(String issueStatus) { this.issueStatus = issueStatus; }

    }


    public static class AgentAuditRuleCoverageVO {
        private String auditRuleCode;
        private String auditRuleName;
        private String auditRuleType;
        private Boolean enabled;
        private Boolean redLineRule;
        private Boolean blockRelease;
        private Integer coveredObjectCount;
        private Integer hitIssueCount;
        private BigDecimal coverageRate;

        public String getAuditRuleCode() { return auditRuleCode; }
        public void setAuditRuleCode(String auditRuleCode) { this.auditRuleCode = auditRuleCode; }


        public String getAuditRuleName() { return auditRuleName; }
        public void setAuditRuleName(String auditRuleName) { this.auditRuleName = auditRuleName; }


        public String getAuditRuleType() { return auditRuleType; }
        public void setAuditRuleType(String auditRuleType) { this.auditRuleType = auditRuleType; }


        public Boolean getEnabled() { return enabled; }
        public void setEnabled(Boolean enabled) { this.enabled = enabled; }


        public Boolean getRedLineRule() { return redLineRule; }
        public void setRedLineRule(Boolean redLineRule) { this.redLineRule = redLineRule; }


        public Boolean getBlockRelease() { return blockRelease; }
        public void setBlockRelease(Boolean blockRelease) { this.blockRelease = blockRelease; }


        public Integer getCoveredObjectCount() { return coveredObjectCount; }
        public void setCoveredObjectCount(Integer coveredObjectCount) { this.coveredObjectCount = coveredObjectCount; }


        public Integer getHitIssueCount() { return hitIssueCount; }
        public void setHitIssueCount(Integer hitIssueCount) { this.hitIssueCount = hitIssueCount; }


        public BigDecimal getCoverageRate() { return coverageRate; }
        public void setCoverageRate(BigDecimal coverageRate) { this.coverageRate = coverageRate; }

    }


    public static class AgentReleaseGateCheckVO {
        private String checkCode;
        private String checkName;
        private String checkType;
        private Boolean required;
        private Boolean passed;
        private Boolean blockRelease;
        private String failedReason;
        private String fixSuggestion;

        public String getCheckCode() { return checkCode; }
        public void setCheckCode(String checkCode) { this.checkCode = checkCode; }


        public String getCheckName() { return checkName; }
        public void setCheckName(String checkName) { this.checkName = checkName; }


        public String getCheckType() { return checkType; }
        public void setCheckType(String checkType) { this.checkType = checkType; }


        public Boolean getRequired() { return required; }
        public void setRequired(Boolean required) { this.required = required; }


        public Boolean getPassed() { return passed; }
        public void setPassed(Boolean passed) { this.passed = passed; }


        public Boolean getBlockRelease() { return blockRelease; }
        public void setBlockRelease(Boolean blockRelease) { this.blockRelease = blockRelease; }


        public String getFailedReason() { return failedReason; }
        public void setFailedReason(String failedReason) { this.failedReason = failedReason; }


        public String getFixSuggestion() { return fixSuggestion; }
        public void setFixSuggestion(String fixSuggestion) { this.fixSuggestion = fixSuggestion; }

    }


    public static class AgentAuditFixSuggestionVO {
        private Long suggestionId;
        private Long issueId;
        private String fixType;
        private String priority;
        private String targetFilePath;
        private String suggestedFixText;
        private String acceptanceCriteria;
        private Boolean autoFixAllowed;

        public Long getSuggestionId() { return suggestionId; }
        public void setSuggestionId(Long suggestionId) { this.suggestionId = suggestionId; }


        public Long getIssueId() { return issueId; }
        public void setIssueId(Long issueId) { this.issueId = issueId; }


        public String getFixType() { return fixType; }
        public void setFixType(String fixType) { this.fixType = fixType; }


        public String getPriority() { return priority; }
        public void setPriority(String priority) { this.priority = priority; }


        public String getTargetFilePath() { return targetFilePath; }
        public void setTargetFilePath(String targetFilePath) { this.targetFilePath = targetFilePath; }


        public String getSuggestedFixText() { return suggestedFixText; }
        public void setSuggestedFixText(String suggestedFixText) { this.suggestedFixText = suggestedFixText; }


        public String getAcceptanceCriteria() { return acceptanceCriteria; }
        public void setAcceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; }


        public Boolean getAutoFixAllowed() { return autoFixAllowed; }
        public void setAutoFixAllowed(Boolean autoFixAllowed) { this.autoFixAllowed = autoFixAllowed; }

    }

}
