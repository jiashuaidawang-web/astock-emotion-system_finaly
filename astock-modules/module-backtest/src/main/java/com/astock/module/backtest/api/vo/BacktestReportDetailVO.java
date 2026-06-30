package com.astock.module.backtest.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class BacktestReportDetailVO {
    private Long reportId;
    private Long taskId;
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private BacktestReportHeaderVO header;
    private BacktestTaskParamVO taskParam;
    private BacktestMetricSummaryVO metricSummary;
    private List<BacktestMetricCardVO> metricCards;
    private List<BacktestEquityCurvePointVO> equityCurve;
    private List<BacktestLayerStatVO> layerStats;
    private BacktestRiskEffectVO riskEffect;
    private List<BacktestFailureCaseVO> failureCases;
    private BacktestRuleVersionSnapshotVO ruleVersionSnapshot;
    private BacktestRuleVersionDiffVO ruleVersionDiff;
    private BacktestDataQualitySummaryVO dataQuality;
    private BacktestFutureLeakageSummaryVO futureLeakageSummary;
    private List<BacktestOptimizationAdviceVO> optimizationAdvices;
    private String conclusion;
    private List<String> riskTips;

    public Long getReportId() { return reportId; }
    public void setReportId(Long reportId) { this.reportId = reportId; }


    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }


    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public BacktestReportHeaderVO getHeader() { return header; }
    public void setHeader(BacktestReportHeaderVO header) { this.header = header; }


    public BacktestTaskParamVO getTaskParam() { return taskParam; }
    public void setTaskParam(BacktestTaskParamVO taskParam) { this.taskParam = taskParam; }


    public BacktestMetricSummaryVO getMetricSummary() { return metricSummary; }
    public void setMetricSummary(BacktestMetricSummaryVO metricSummary) { this.metricSummary = metricSummary; }


    public List<BacktestMetricCardVO> getMetricCards() { return metricCards; }
    public void setMetricCards(List<BacktestMetricCardVO> metricCards) { this.metricCards = metricCards; }


    public List<BacktestEquityCurvePointVO> getEquityCurve() { return equityCurve; }
    public void setEquityCurve(List<BacktestEquityCurvePointVO> equityCurve) { this.equityCurve = equityCurve; }


    public List<BacktestLayerStatVO> getLayerStats() { return layerStats; }
    public void setLayerStats(List<BacktestLayerStatVO> layerStats) { this.layerStats = layerStats; }


    public BacktestRiskEffectVO getRiskEffect() { return riskEffect; }
    public void setRiskEffect(BacktestRiskEffectVO riskEffect) { this.riskEffect = riskEffect; }


    public List<BacktestFailureCaseVO> getFailureCases() { return failureCases; }
    public void setFailureCases(List<BacktestFailureCaseVO> failureCases) { this.failureCases = failureCases; }


    public BacktestRuleVersionSnapshotVO getRuleVersionSnapshot() { return ruleVersionSnapshot; }
    public void setRuleVersionSnapshot(BacktestRuleVersionSnapshotVO ruleVersionSnapshot) { this.ruleVersionSnapshot = ruleVersionSnapshot; }


    public BacktestRuleVersionDiffVO getRuleVersionDiff() { return ruleVersionDiff; }
    public void setRuleVersionDiff(BacktestRuleVersionDiffVO ruleVersionDiff) { this.ruleVersionDiff = ruleVersionDiff; }


    public BacktestDataQualitySummaryVO getDataQuality() { return dataQuality; }
    public void setDataQuality(BacktestDataQualitySummaryVO dataQuality) { this.dataQuality = dataQuality; }


    public BacktestFutureLeakageSummaryVO getFutureLeakageSummary() { return futureLeakageSummary; }
    public void setFutureLeakageSummary(BacktestFutureLeakageSummaryVO futureLeakageSummary) { this.futureLeakageSummary = futureLeakageSummary; }


    public List<BacktestOptimizationAdviceVO> getOptimizationAdvices() { return optimizationAdvices; }
    public void setOptimizationAdvices(List<BacktestOptimizationAdviceVO> optimizationAdvices) { this.optimizationAdvices = optimizationAdvices; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class BacktestReportHeaderVO {
        private Long reportId;
        private String reportName;
        private String reportStatus;
        private String objectType;
        private String credibilityLevel;
        private Boolean dataCheckPassed;
        private Boolean futureLeakageCheckPassed;
        private LocalDateTime generatedAt;
        private String reportSummary;

        public Long getReportId() { return reportId; }
        public void setReportId(Long reportId) { this.reportId = reportId; }


        public String getReportName() { return reportName; }
        public void setReportName(String reportName) { this.reportName = reportName; }


        public String getReportStatus() { return reportStatus; }
        public void setReportStatus(String reportStatus) { this.reportStatus = reportStatus; }


        public String getObjectType() { return objectType; }
        public void setObjectType(String objectType) { this.objectType = objectType; }


        public String getCredibilityLevel() { return credibilityLevel; }
        public void setCredibilityLevel(String credibilityLevel) { this.credibilityLevel = credibilityLevel; }


        public Boolean getDataCheckPassed() { return dataCheckPassed; }
        public void setDataCheckPassed(Boolean dataCheckPassed) { this.dataCheckPassed = dataCheckPassed; }


        public Boolean getFutureLeakageCheckPassed() { return futureLeakageCheckPassed; }
        public void setFutureLeakageCheckPassed(Boolean futureLeakageCheckPassed) { this.futureLeakageCheckPassed = futureLeakageCheckPassed; }


        public LocalDateTime getGeneratedAt() { return generatedAt; }
        public void setGeneratedAt(LocalDateTime generatedAt) { this.generatedAt = generatedAt; }


        public String getReportSummary() { return reportSummary; }
        public void setReportSummary(String reportSummary) { this.reportSummary = reportSummary; }

    }


    public static class BacktestTaskParamVO {
        private Long taskId;
        private String objectType;
        private Long ruleVersionId;
        private Long compareRuleVersionId;
        private LocalDate startDate;
        private LocalDate endDate;
        private List<String> layerDimensions;
        private List<String> metrics;
        private String paramText;

        public Long getTaskId() { return taskId; }
        public void setTaskId(Long taskId) { this.taskId = taskId; }


        public String getObjectType() { return objectType; }
        public void setObjectType(String objectType) { this.objectType = objectType; }


        public Long getRuleVersionId() { return ruleVersionId; }
        public void setRuleVersionId(Long ruleVersionId) { this.ruleVersionId = ruleVersionId; }


        public Long getCompareRuleVersionId() { return compareRuleVersionId; }
        public void setCompareRuleVersionId(Long compareRuleVersionId) { this.compareRuleVersionId = compareRuleVersionId; }


        public LocalDate getStartDate() { return startDate; }
        public void setStartDate(LocalDate startDate) { this.startDate = startDate; }


        public LocalDate getEndDate() { return endDate; }
        public void setEndDate(LocalDate endDate) { this.endDate = endDate; }


        public List<String> getLayerDimensions() { return layerDimensions; }
        public void setLayerDimensions(List<String> layerDimensions) { this.layerDimensions = layerDimensions; }


        public List<String> getMetrics() { return metrics; }
        public void setMetrics(List<String> metrics) { this.metrics = metrics; }


        public String getParamText() { return paramText; }
        public void setParamText(String paramText) { this.paramText = paramText; }

    }


    public static class BacktestMetricSummaryVO {
        private Integer signalCount;
        private Integer validSignalCount;
        private Integer failureCaseCount;
        private BigDecimal future1dAvgReturn;
        private BigDecimal future3dAvgReturn;
        private BigDecimal future5dAvgReturn;
        private BigDecimal maxDrawdown;
        private BigDecimal winRate;
        private BigDecimal riskVetoEffectScore;

        public Integer getSignalCount() { return signalCount; }
        public void setSignalCount(Integer signalCount) { this.signalCount = signalCount; }


        public Integer getValidSignalCount() { return validSignalCount; }
        public void setValidSignalCount(Integer validSignalCount) { this.validSignalCount = validSignalCount; }


        public Integer getFailureCaseCount() { return failureCaseCount; }
        public void setFailureCaseCount(Integer failureCaseCount) { this.failureCaseCount = failureCaseCount; }


        public BigDecimal getFuture1dAvgReturn() { return future1dAvgReturn; }
        public void setFuture1dAvgReturn(BigDecimal future1dAvgReturn) { this.future1dAvgReturn = future1dAvgReturn; }


        public BigDecimal getFuture3dAvgReturn() { return future3dAvgReturn; }
        public void setFuture3dAvgReturn(BigDecimal future3dAvgReturn) { this.future3dAvgReturn = future3dAvgReturn; }


        public BigDecimal getFuture5dAvgReturn() { return future5dAvgReturn; }
        public void setFuture5dAvgReturn(BigDecimal future5dAvgReturn) { this.future5dAvgReturn = future5dAvgReturn; }


        public BigDecimal getMaxDrawdown() { return maxDrawdown; }
        public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }


        public BigDecimal getWinRate() { return winRate; }
        public void setWinRate(BigDecimal winRate) { this.winRate = winRate; }


        public BigDecimal getRiskVetoEffectScore() { return riskVetoEffectScore; }
        public void setRiskVetoEffectScore(BigDecimal riskVetoEffectScore) { this.riskVetoEffectScore = riskVetoEffectScore; }

    }


    public static class BacktestMetricCardVO {
        private String metricCode;
        private String metricName;
        private String metricValue;
        private String metricLevel;
        private String metricText;

        public String getMetricCode() { return metricCode; }
        public void setMetricCode(String metricCode) { this.metricCode = metricCode; }


        public String getMetricName() { return metricName; }
        public void setMetricName(String metricName) { this.metricName = metricName; }


        public String getMetricValue() { return metricValue; }
        public void setMetricValue(String metricValue) { this.metricValue = metricValue; }


        public String getMetricLevel() { return metricLevel; }
        public void setMetricLevel(String metricLevel) { this.metricLevel = metricLevel; }


        public String getMetricText() { return metricText; }
        public void setMetricText(String metricText) { this.metricText = metricText; }

    }


    public static class BacktestEquityCurvePointVO {
        private LocalDate tradeDate;
        private BigDecimal equityValue;
        private BigDecimal drawdown;
        private String pointText;

        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


        public BigDecimal getEquityValue() { return equityValue; }
        public void setEquityValue(BigDecimal equityValue) { this.equityValue = equityValue; }


        public BigDecimal getDrawdown() { return drawdown; }
        public void setDrawdown(BigDecimal drawdown) { this.drawdown = drawdown; }


        public String getPointText() { return pointText; }
        public void setPointText(String pointText) { this.pointText = pointText; }

    }


    public static class BacktestLayerStatVO {
        private String layerDimension;
        private String layerValue;
        private Integer sampleCount;
        private BigDecimal future3dAvgReturn;
        private BigDecimal maxDrawdown;
        private BigDecimal winRate;
        private String layerText;

        public String getLayerDimension() { return layerDimension; }
        public void setLayerDimension(String layerDimension) { this.layerDimension = layerDimension; }


        public String getLayerValue() { return layerValue; }
        public void setLayerValue(String layerValue) { this.layerValue = layerValue; }


        public Integer getSampleCount() { return sampleCount; }
        public void setSampleCount(Integer sampleCount) { this.sampleCount = sampleCount; }


        public BigDecimal getFuture3dAvgReturn() { return future3dAvgReturn; }
        public void setFuture3dAvgReturn(BigDecimal future3dAvgReturn) { this.future3dAvgReturn = future3dAvgReturn; }


        public BigDecimal getMaxDrawdown() { return maxDrawdown; }
        public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }


        public BigDecimal getWinRate() { return winRate; }
        public void setWinRate(BigDecimal winRate) { this.winRate = winRate; }


        public String getLayerText() { return layerText; }
        public void setLayerText(String layerText) { this.layerText = layerText; }

    }


    public static class BacktestRiskEffectVO {
        private Integer riskVetoCount;
        private BigDecimal vetoEffectScore;
        private String riskEffectText;

        public Integer getRiskVetoCount() { return riskVetoCount; }
        public void setRiskVetoCount(Integer riskVetoCount) { this.riskVetoCount = riskVetoCount; }


        public BigDecimal getVetoEffectScore() { return vetoEffectScore; }
        public void setVetoEffectScore(BigDecimal vetoEffectScore) { this.vetoEffectScore = vetoEffectScore; }


        public String getRiskEffectText() { return riskEffectText; }
        public void setRiskEffectText(String riskEffectText) { this.riskEffectText = riskEffectText; }

    }


    public static class BacktestFailureCaseVO {
        private Long caseId;
        private LocalDate tradeDate;
        private String stockCode;
        private String failureReason;
        private BigDecimal maxDrawdown;
        private String caseText;

        public Long getCaseId() { return caseId; }
        public void setCaseId(Long caseId) { this.caseId = caseId; }


        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getFailureReason() { return failureReason; }
        public void setFailureReason(String failureReason) { this.failureReason = failureReason; }


        public BigDecimal getMaxDrawdown() { return maxDrawdown; }
        public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }


        public String getCaseText() { return caseText; }
        public void setCaseText(String caseText) { this.caseText = caseText; }

    }


    public static class BacktestRuleVersionSnapshotVO {
        private Long ruleVersionId;
        private String ruleCode;
        private String versionNo;
        private String configSnapshotText;

        public Long getRuleVersionId() { return ruleVersionId; }
        public void setRuleVersionId(Long ruleVersionId) { this.ruleVersionId = ruleVersionId; }


        public String getRuleCode() { return ruleCode; }
        public void setRuleCode(String ruleCode) { this.ruleCode = ruleCode; }


        public String getVersionNo() { return versionNo; }
        public void setVersionNo(String versionNo) { this.versionNo = versionNo; }


        public String getConfigSnapshotText() { return configSnapshotText; }
        public void setConfigSnapshotText(String configSnapshotText) { this.configSnapshotText = configSnapshotText; }

    }


    public static class BacktestRuleVersionDiffVO {
        private Long baseVersionId;
        private Long compareVersionId;
        private String diffText;

        public Long getBaseVersionId() { return baseVersionId; }
        public void setBaseVersionId(Long baseVersionId) { this.baseVersionId = baseVersionId; }


        public Long getCompareVersionId() { return compareVersionId; }
        public void setCompareVersionId(Long compareVersionId) { this.compareVersionId = compareVersionId; }


        public String getDiffText() { return diffText; }
        public void setDiffText(String diffText) { this.diffText = diffText; }

    }


    public static class BacktestDataQualitySummaryVO {
        private Boolean dataCheckPassed;
        private BigDecimal completenessRatio;
        private String qualityText;

        public Boolean getDataCheckPassed() { return dataCheckPassed; }
        public void setDataCheckPassed(Boolean dataCheckPassed) { this.dataCheckPassed = dataCheckPassed; }


        public BigDecimal getCompletenessRatio() { return completenessRatio; }
        public void setCompletenessRatio(BigDecimal completenessRatio) { this.completenessRatio = completenessRatio; }


        public String getQualityText() { return qualityText; }
        public void setQualityText(String qualityText) { this.qualityText = qualityText; }

    }


    public static class BacktestFutureLeakageSummaryVO {
        private Boolean futureLeakageCheckPassed;
        private Integer failedCheckCount;
        private String summaryText;

        public Boolean getFutureLeakageCheckPassed() { return futureLeakageCheckPassed; }
        public void setFutureLeakageCheckPassed(Boolean futureLeakageCheckPassed) { this.futureLeakageCheckPassed = futureLeakageCheckPassed; }


        public Integer getFailedCheckCount() { return failedCheckCount; }
        public void setFailedCheckCount(Integer failedCheckCount) { this.failedCheckCount = failedCheckCount; }


        public String getSummaryText() { return summaryText; }
        public void setSummaryText(String summaryText) { this.summaryText = summaryText; }

    }


    public static class BacktestOptimizationAdviceVO {
        private String adviceCode;
        private String adviceType;
        private String priority;
        private String adviceText;
        private Boolean createRuleDraftAllowed;

        public String getAdviceCode() { return adviceCode; }
        public void setAdviceCode(String adviceCode) { this.adviceCode = adviceCode; }


        public String getAdviceType() { return adviceType; }
        public void setAdviceType(String adviceType) { this.adviceType = adviceType; }


        public String getPriority() { return priority; }
        public void setPriority(String priority) { this.priority = priority; }


        public String getAdviceText() { return adviceText; }
        public void setAdviceText(String adviceText) { this.adviceText = adviceText; }


        public Boolean getCreateRuleDraftAllowed() { return createRuleDraftAllowed; }
        public void setCreateRuleDraftAllowed(Boolean createRuleDraftAllowed) { this.createRuleDraftAllowed = createRuleDraftAllowed; }

    }

}
