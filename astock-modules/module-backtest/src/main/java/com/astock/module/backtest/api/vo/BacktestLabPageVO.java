package com.astock.module.backtest.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class BacktestLabPageVO {
    private LocalDate defaultStartDate;
    private LocalDate defaultEndDate;
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private BacktestLabOverviewVO overview;
    private BacktestTaskCreateConfigVO createConfig;
    private List<BacktestObjectTypeVO> supportedObjectTypes;
    private List<RuleVersionBriefVO> ruleVersions;
    private List<BacktestTaskVO> recentTasks;
    private List<BacktestTaskVO> runningTasks;
    private List<BacktestDataCoverageVO> dataCoverages;
    private List<FutureLeakageCheckVO> futureLeakageChecks;
    private List<BacktestPresetTemplateVO> presetTemplates;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getDefaultStartDate() { return defaultStartDate; }
    public void setDefaultStartDate(LocalDate defaultStartDate) { this.defaultStartDate = defaultStartDate; }


    public LocalDate getDefaultEndDate() { return defaultEndDate; }
    public void setDefaultEndDate(LocalDate defaultEndDate) { this.defaultEndDate = defaultEndDate; }


    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public BacktestLabOverviewVO getOverview() { return overview; }
    public void setOverview(BacktestLabOverviewVO overview) { this.overview = overview; }


    public BacktestTaskCreateConfigVO getCreateConfig() { return createConfig; }
    public void setCreateConfig(BacktestTaskCreateConfigVO createConfig) { this.createConfig = createConfig; }


    public List<BacktestObjectTypeVO> getSupportedObjectTypes() { return supportedObjectTypes; }
    public void setSupportedObjectTypes(List<BacktestObjectTypeVO> supportedObjectTypes) { this.supportedObjectTypes = supportedObjectTypes; }


    public List<RuleVersionBriefVO> getRuleVersions() { return ruleVersions; }
    public void setRuleVersions(List<RuleVersionBriefVO> ruleVersions) { this.ruleVersions = ruleVersions; }


    public List<BacktestTaskVO> getRecentTasks() { return recentTasks; }
    public void setRecentTasks(List<BacktestTaskVO> recentTasks) { this.recentTasks = recentTasks; }


    public List<BacktestTaskVO> getRunningTasks() { return runningTasks; }
    public void setRunningTasks(List<BacktestTaskVO> runningTasks) { this.runningTasks = runningTasks; }


    public List<BacktestDataCoverageVO> getDataCoverages() { return dataCoverages; }
    public void setDataCoverages(List<BacktestDataCoverageVO> dataCoverages) { this.dataCoverages = dataCoverages; }


    public List<FutureLeakageCheckVO> getFutureLeakageChecks() { return futureLeakageChecks; }
    public void setFutureLeakageChecks(List<FutureLeakageCheckVO> futureLeakageChecks) { this.futureLeakageChecks = futureLeakageChecks; }


    public List<BacktestPresetTemplateVO> getPresetTemplates() { return presetTemplates; }
    public void setPresetTemplates(List<BacktestPresetTemplateVO> presetTemplates) { this.presetTemplates = presetTemplates; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class BacktestLabOverviewVO {
        private Integer totalTaskCount;
        private Integer runningTaskCount;
        private Integer successTaskCount;
        private Integer failedTaskCount;
        private Long latestSuccessTaskId;
        private Long latestSuccessReportId;
        private LocalDate dataCoverageStartDate;
        private LocalDate dataCoverageEndDate;
        private String overviewText;

        public Integer getTotalTaskCount() { return totalTaskCount; }
        public void setTotalTaskCount(Integer totalTaskCount) { this.totalTaskCount = totalTaskCount; }


        public Integer getRunningTaskCount() { return runningTaskCount; }
        public void setRunningTaskCount(Integer runningTaskCount) { this.runningTaskCount = runningTaskCount; }


        public Integer getSuccessTaskCount() { return successTaskCount; }
        public void setSuccessTaskCount(Integer successTaskCount) { this.successTaskCount = successTaskCount; }


        public Integer getFailedTaskCount() { return failedTaskCount; }
        public void setFailedTaskCount(Integer failedTaskCount) { this.failedTaskCount = failedTaskCount; }


        public Long getLatestSuccessTaskId() { return latestSuccessTaskId; }
        public void setLatestSuccessTaskId(Long latestSuccessTaskId) { this.latestSuccessTaskId = latestSuccessTaskId; }


        public Long getLatestSuccessReportId() { return latestSuccessReportId; }
        public void setLatestSuccessReportId(Long latestSuccessReportId) { this.latestSuccessReportId = latestSuccessReportId; }


        public LocalDate getDataCoverageStartDate() { return dataCoverageStartDate; }
        public void setDataCoverageStartDate(LocalDate dataCoverageStartDate) { this.dataCoverageStartDate = dataCoverageStartDate; }


        public LocalDate getDataCoverageEndDate() { return dataCoverageEndDate; }
        public void setDataCoverageEndDate(LocalDate dataCoverageEndDate) { this.dataCoverageEndDate = dataCoverageEndDate; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class BacktestTaskCreateConfigVO {
        private Boolean createAllowed;
        private String disabledReason;
        private String defaultTaskName;
        private String defaultObjectType;
        private Long defaultRuleVersionId;
        private LocalDate defaultStartDate;
        private LocalDate defaultEndDate;
        private Boolean defaultFutureLeakageCheckEnabled;
        private Boolean defaultSaveFailureCases;
        private Boolean defaultGenerateReport;
        private String configText;

        public Boolean getCreateAllowed() { return createAllowed; }
        public void setCreateAllowed(Boolean createAllowed) { this.createAllowed = createAllowed; }


        public String getDisabledReason() { return disabledReason; }
        public void setDisabledReason(String disabledReason) { this.disabledReason = disabledReason; }


        public String getDefaultTaskName() { return defaultTaskName; }
        public void setDefaultTaskName(String defaultTaskName) { this.defaultTaskName = defaultTaskName; }


        public String getDefaultObjectType() { return defaultObjectType; }
        public void setDefaultObjectType(String defaultObjectType) { this.defaultObjectType = defaultObjectType; }


        public Long getDefaultRuleVersionId() { return defaultRuleVersionId; }
        public void setDefaultRuleVersionId(Long defaultRuleVersionId) { this.defaultRuleVersionId = defaultRuleVersionId; }


        public LocalDate getDefaultStartDate() { return defaultStartDate; }
        public void setDefaultStartDate(LocalDate defaultStartDate) { this.defaultStartDate = defaultStartDate; }


        public LocalDate getDefaultEndDate() { return defaultEndDate; }
        public void setDefaultEndDate(LocalDate defaultEndDate) { this.defaultEndDate = defaultEndDate; }


        public Boolean getDefaultFutureLeakageCheckEnabled() { return defaultFutureLeakageCheckEnabled; }
        public void setDefaultFutureLeakageCheckEnabled(Boolean defaultFutureLeakageCheckEnabled) { this.defaultFutureLeakageCheckEnabled = defaultFutureLeakageCheckEnabled; }


        public Boolean getDefaultSaveFailureCases() { return defaultSaveFailureCases; }
        public void setDefaultSaveFailureCases(Boolean defaultSaveFailureCases) { this.defaultSaveFailureCases = defaultSaveFailureCases; }


        public Boolean getDefaultGenerateReport() { return defaultGenerateReport; }
        public void setDefaultGenerateReport(Boolean defaultGenerateReport) { this.defaultGenerateReport = defaultGenerateReport; }


        public String getConfigText() { return configText; }
        public void setConfigText(String configText) { this.configText = configText; }

    }


    public static class BacktestObjectTypeVO {
        private String objectType;
        private String objectTypeName;
        private Boolean enabled;
        private String disabledReason;
        private Boolean requireCycleSample;
        private Boolean requirePatternSignalSnapshot;
        private Boolean requireRiskSignalSnapshot;
        private List<String> supportedLayerDimensions;
        private List<String> supportedMetrics;

        public String getObjectType() { return objectType; }
        public void setObjectType(String objectType) { this.objectType = objectType; }


        public String getObjectTypeName() { return objectTypeName; }
        public void setObjectTypeName(String objectTypeName) { this.objectTypeName = objectTypeName; }


        public Boolean getEnabled() { return enabled; }
        public void setEnabled(Boolean enabled) { this.enabled = enabled; }


        public String getDisabledReason() { return disabledReason; }
        public void setDisabledReason(String disabledReason) { this.disabledReason = disabledReason; }


        public Boolean getRequireCycleSample() { return requireCycleSample; }
        public void setRequireCycleSample(Boolean requireCycleSample) { this.requireCycleSample = requireCycleSample; }


        public Boolean getRequirePatternSignalSnapshot() { return requirePatternSignalSnapshot; }
        public void setRequirePatternSignalSnapshot(Boolean requirePatternSignalSnapshot) { this.requirePatternSignalSnapshot = requirePatternSignalSnapshot; }


        public Boolean getRequireRiskSignalSnapshot() { return requireRiskSignalSnapshot; }
        public void setRequireRiskSignalSnapshot(Boolean requireRiskSignalSnapshot) { this.requireRiskSignalSnapshot = requireRiskSignalSnapshot; }


        public List<String> getSupportedLayerDimensions() { return supportedLayerDimensions; }
        public void setSupportedLayerDimensions(List<String> supportedLayerDimensions) { this.supportedLayerDimensions = supportedLayerDimensions; }


        public List<String> getSupportedMetrics() { return supportedMetrics; }
        public void setSupportedMetrics(List<String> supportedMetrics) { this.supportedMetrics = supportedMetrics; }

    }


    public static class RuleVersionBriefVO {
        private Long ruleVersionId;
        private String ruleCode;
        private String ruleName;
        private String ruleType;
        private String versionNo;
        private String versionName;
        private Boolean active;
        private Boolean backtestEnabled;
        private String latestBacktestStatus;

        public Long getRuleVersionId() { return ruleVersionId; }
        public void setRuleVersionId(Long ruleVersionId) { this.ruleVersionId = ruleVersionId; }


        public String getRuleCode() { return ruleCode; }
        public void setRuleCode(String ruleCode) { this.ruleCode = ruleCode; }


        public String getRuleName() { return ruleName; }
        public void setRuleName(String ruleName) { this.ruleName = ruleName; }


        public String getRuleType() { return ruleType; }
        public void setRuleType(String ruleType) { this.ruleType = ruleType; }


        public String getVersionNo() { return versionNo; }
        public void setVersionNo(String versionNo) { this.versionNo = versionNo; }


        public String getVersionName() { return versionName; }
        public void setVersionName(String versionName) { this.versionName = versionName; }


        public Boolean getActive() { return active; }
        public void setActive(Boolean active) { this.active = active; }


        public Boolean getBacktestEnabled() { return backtestEnabled; }
        public void setBacktestEnabled(Boolean backtestEnabled) { this.backtestEnabled = backtestEnabled; }


        public String getLatestBacktestStatus() { return latestBacktestStatus; }
        public void setLatestBacktestStatus(String latestBacktestStatus) { this.latestBacktestStatus = latestBacktestStatus; }

    }


    public static class BacktestTaskVO {
        private Long taskId;
        private String taskName;
        private String objectType;
        private Long ruleVersionId;
        private LocalDate startDate;
        private LocalDate endDate;
        private Integer sampleCount;
        private String taskStatus;
        private BigDecimal progressPercent;
        private Boolean futureLeakageCheckPassed;
        private Boolean dataCheckPassed;
        private Boolean reportGenerated;
        private Long reportId;
        private String taskSummary;

        public Long getTaskId() { return taskId; }
        public void setTaskId(Long taskId) { this.taskId = taskId; }


        public String getTaskName() { return taskName; }
        public void setTaskName(String taskName) { this.taskName = taskName; }


        public String getObjectType() { return objectType; }
        public void setObjectType(String objectType) { this.objectType = objectType; }


        public Long getRuleVersionId() { return ruleVersionId; }
        public void setRuleVersionId(Long ruleVersionId) { this.ruleVersionId = ruleVersionId; }


        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate startDate) { this.startDate = startDate; }


        public LocalDate getEndDate() { return endDate; }
        public void setEndDate(LocalDate endDate) { this.endDate = endDate; }


        public Integer getSampleCount() { return sampleCount; }
        public void setSampleCount(Integer sampleCount) { this.sampleCount = sampleCount; }


        public String getTaskStatus() { return taskStatus; }
        public void setTaskStatus(String taskStatus) { this.taskStatus = taskStatus; }


        public BigDecimal getProgressPercent() { return progressPercent; }
        public void setProgressPercent(BigDecimal progressPercent) { this.progressPercent = progressPercent; }


        public Boolean getFutureLeakageCheckPassed() { return futureLeakageCheckPassed; }
        public void setFutureLeakageCheckPassed(Boolean futureLeakageCheckPassed) { this.futureLeakageCheckPassed = futureLeakageCheckPassed; }


        public Boolean getDataCheckPassed() { return dataCheckPassed; }
        public void setDataCheckPassed(Boolean dataCheckPassed) { this.dataCheckPassed = dataCheckPassed; }


        public Boolean getReportGenerated() { return reportGenerated; }
        public void setReportGenerated(Boolean reportGenerated) { this.reportGenerated = reportGenerated; }


        public Long getReportId() { return reportId; }
        public void setReportId(Long reportId) { this.reportId = reportId; }


        public String getTaskSummary() { return taskSummary; }
        public void setTaskSummary(String taskSummary) { this.taskSummary = taskSummary; }

    }


    public static class BacktestDataCoverageVO {
        private String dataDomain;
        private LocalDate coverageStartDate;
        private LocalDate coverageEndDate;
        private Integer expectedTradeDayCount;
        private Integer actualTradeDayCount;
        private BigDecimal completenessRatio;
        private Boolean backtestAvailable;
        private String coverageText;

        public String getDataDomain() { return dataDomain; }
        public void setDataDomain(String dataDomain) { this.dataDomain = dataDomain; }


        public LocalDate getCoverageStartDate() { return coverageStartDate; }
        public void setCoverageStartDate(LocalDate coverageStartDate) { this.coverageStartDate = coverageStartDate; }


        public LocalDate getCoverageEndDate() { return coverageEndDate; }
        public void setCoverageEndDate(LocalDate coverageEndDate) { this.coverageEndDate = coverageEndDate; }


        public Integer getExpectedTradeDayCount() { return expectedTradeDayCount; }
        public void setExpectedTradeDayCount(Integer expectedTradeDayCount) { this.expectedTradeDayCount = expectedTradeDayCount; }


        public Integer getActualTradeDayCount() { return actualTradeDayCount; }
        public void setActualTradeDayCount(Integer actualTradeDayCount) { this.actualTradeDayCount = actualTradeDayCount; }


        public BigDecimal getCompletenessRatio() { return completenessRatio; }
        public void setCompletenessRatio(BigDecimal completenessRatio) { this.completenessRatio = completenessRatio; }


        public Boolean getBacktestAvailable() { return backtestAvailable; }
        public void setBacktestAvailable(Boolean backtestAvailable) { this.backtestAvailable = backtestAvailable; }


        public String getCoverageText() { return coverageText; }
        public void setCoverageText(String coverageText) { this.coverageText = coverageText; }

    }


    public static class FutureLeakageCheckVO {
        private String checkCode;
        private String checkName;
        private Boolean passed;
        private String riskLevel;
        private String relatedField;
        private String relatedTable;
        private String failureReason;
        private String fixSuggestion;

        public String getCheckCode() { return checkCode; }
        public void setCheckCode(String checkCode) { this.checkCode = checkCode; }


        public String getCheckName() { return checkName; }
        public void setCheckName(String checkName) { this.checkName = checkName; }


        public Boolean getPassed() { return passed; }
        public void setPassed(Boolean passed) { this.passed = passed; }


        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public String getRelatedField() { return relatedField; }
        public void setRelatedField(String relatedField) { this.relatedField = relatedField; }


        public String getRelatedTable() { return relatedTable; }
        public void setRelatedTable(String relatedTable) { this.relatedTable = relatedTable; }


        public String getFailureReason() { return failureReason; }
        public void setFailureReason(String failureReason) { this.failureReason = failureReason; }


        public String getFixSuggestion() { return fixSuggestion; }
        public void setFixSuggestion(String fixSuggestion) { this.fixSuggestion = fixSuggestion; }

    }


    public static class BacktestPresetTemplateVO {
        private Long templateId;
        private String templateCode;
        private String templateName;
        private String objectType;
        private Long defaultRuleVersionId;
        private Boolean systemBuiltIn;
        private String templateText;

        public Long getTemplateId() { return templateId; }
        public void setTemplateId(Long templateId) { this.templateId = templateId; }


        public String getTemplateCode() { return templateCode; }
        public void setTemplateCode(String templateCode) { this.templateCode = templateCode; }


        public String getTemplateName() { return templateName; }
        public void setTemplateName(String templateName) { this.templateName = templateName; }


        public String getObjectType() { return objectType; }
        public void setObjectType(String objectType) { this.objectType = objectType; }


        public Long getDefaultRuleVersionId() { return defaultRuleVersionId; }
        public void setDefaultRuleVersionId(Long defaultRuleVersionId) { this.defaultRuleVersionId = defaultRuleVersionId; }


        public Boolean getSystemBuiltIn() { return systemBuiltIn; }
        public void setSystemBuiltIn(Boolean systemBuiltIn) { this.systemBuiltIn = systemBuiltIn; }


        public String getTemplateText() { return templateText; }
        public void setTemplateText(String templateText) { this.templateText = templateText; }

    }

}
