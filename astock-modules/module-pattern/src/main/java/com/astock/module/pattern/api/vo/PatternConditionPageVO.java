package com.astock.module.pattern.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class PatternConditionPageVO {
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private PatternConditionOverviewVO overview;
    private List<PatternWatchObjectVO> watchPool;
    private List<PatternTypeStatisticsVO> patternTypeStatistics;
    private List<PatternSignalVO> signals;
    private List<PatternSignalVO> conditionMetSignals;
    private List<PatternSignalVO> observingSignals;
    private List<PatternSignalVO> riskVetoSignals;
    private List<PatternSignalVO> invalidatedSignals;
    private List<PatternStageMatrixVO> stageMatrix;
    private List<PatternBacktestSupportVO> backtestSupports;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public PatternConditionOverviewVO getOverview() { return overview; }
    public void setOverview(PatternConditionOverviewVO overview) { this.overview = overview; }


    public List<PatternWatchObjectVO> getWatchPool() { return watchPool; }
    public void setWatchPool(List<PatternWatchObjectVO> watchPool) { this.watchPool = watchPool; }


    public List<PatternTypeStatisticsVO> getPatternTypeStatistics() { return patternTypeStatistics; }
    public void setPatternTypeStatistics(List<PatternTypeStatisticsVO> patternTypeStatistics) { this.patternTypeStatistics = patternTypeStatistics; }


    public List<PatternSignalVO> getSignals() { return signals; }
    public void setSignals(List<PatternSignalVO> signals) { this.signals = signals; }


    public List<PatternSignalVO> getConditionMetSignals() { return conditionMetSignals; }
    public void setConditionMetSignals(List<PatternSignalVO> conditionMetSignals) { this.conditionMetSignals = conditionMetSignals; }


    public List<PatternSignalVO> getObservingSignals() { return observingSignals; }
    public void setObservingSignals(List<PatternSignalVO> observingSignals) { this.observingSignals = observingSignals; }


    public List<PatternSignalVO> getRiskVetoSignals() { return riskVetoSignals; }
    public void setRiskVetoSignals(List<PatternSignalVO> riskVetoSignals) { this.riskVetoSignals = riskVetoSignals; }


    public List<PatternSignalVO> getInvalidatedSignals() { return invalidatedSignals; }
    public void setInvalidatedSignals(List<PatternSignalVO> invalidatedSignals) { this.invalidatedSignals = invalidatedSignals; }


    public List<PatternStageMatrixVO> getStageMatrix() { return stageMatrix; }
    public void setStageMatrix(List<PatternStageMatrixVO> stageMatrix) { this.stageMatrix = stageMatrix; }


    public List<PatternBacktestSupportVO> getBacktestSupports() { return backtestSupports; }
    public void setBacktestSupports(List<PatternBacktestSupportVO> backtestSupports) { this.backtestSupports = backtestSupports; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class PatternConditionOverviewVO {
        private Integer watchObjectCount;
        private Integer calculatedObjectCount;
        private Integer totalSignalCount;
        private Integer conditionMetCount;
        private Integer riskVetoCount;
        private Integer invalidatedCount;
        private String emotionStage;
        private String riskLevel;
        private Boolean retreatStopTriggered;
        private Boolean climaxNoChaseTriggered;
        private String overviewText;

        public Integer getWatchObjectCount() { return watchObjectCount; }
        public void setWatchObjectCount(Integer watchObjectCount) { this.watchObjectCount = watchObjectCount; }


        public Integer getCalculatedObjectCount() { return calculatedObjectCount; }
        public void setCalculatedObjectCount(Integer calculatedObjectCount) { this.calculatedObjectCount = calculatedObjectCount; }


        public Integer getTotalSignalCount() { return totalSignalCount; }
        public void setTotalSignalCount(Integer totalSignalCount) { this.totalSignalCount = totalSignalCount; }


        public Integer getConditionMetCount() { return conditionMetCount; }
        public void setConditionMetCount(Integer conditionMetCount) { this.conditionMetCount = conditionMetCount; }


        public Integer getRiskVetoCount() { return riskVetoCount; }
        public void setRiskVetoCount(Integer riskVetoCount) { this.riskVetoCount = riskVetoCount; }


        public Integer getInvalidatedCount() { return invalidatedCount; }
        public void setInvalidatedCount(Integer invalidatedCount) { this.invalidatedCount = invalidatedCount; }


        public String getEmotionStage() { return emotionStage; }
        public void setEmotionStage(String emotionStage) { this.emotionStage = emotionStage; }


        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public Boolean getRetreatStopTriggered() { return retreatStopTriggered; }
        public void setRetreatStopTriggered(Boolean retreatStopTriggered) { this.retreatStopTriggered = retreatStopTriggered; }


        public Boolean getClimaxNoChaseTriggered() { return climaxNoChaseTriggered; }
        public void setClimaxNoChaseTriggered(Boolean climaxNoChaseTriggered) { this.climaxNoChaseTriggered = climaxNoChaseTriggered; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class PatternWatchObjectVO {
        private String stockCode;
        private String stockName;
        private String watchObjectType;
        private String leaderType;
        private Long mainlineId;
        private String mainlineName;
        private BigDecimal leaderScore;
        private Boolean patternCalculationAllowed;
        private Boolean hasRiskVeto;
        private String watchObjectText;

        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getStockName() { return stockName; }
        public void setStockName(String stockName) { this.stockName = stockName; }


        public String getWatchObjectType() { return watchObjectType; }
        public void setWatchObjectType(String watchObjectType) { this.watchObjectType = watchObjectType; }


        public String getLeaderType() { return leaderType; }
        public void setLeaderType(String leaderType) { this.leaderType = leaderType; }


        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public BigDecimal getLeaderScore() { return leaderScore; }
        public void setLeaderScore(BigDecimal leaderScore) { this.leaderScore = leaderScore; }


        public Boolean getPatternCalculationAllowed() { return patternCalculationAllowed; }
        public void setPatternCalculationAllowed(Boolean patternCalculationAllowed) { this.patternCalculationAllowed = patternCalculationAllowed; }


        public Boolean getHasRiskVeto() { return hasRiskVeto; }
        public void setHasRiskVeto(Boolean hasRiskVeto) { this.hasRiskVeto = hasRiskVeto; }


        public String getWatchObjectText() { return watchObjectText; }
        public void setWatchObjectText(String watchObjectText) { this.watchObjectText = watchObjectText; }

    }


    public static class PatternTypeStatisticsVO {
        private String patternCode;
        private String patternName;
        private Integer applicableObjectCount;
        private Integer conditionMetCount;
        private Integer riskVetoCount;
        private Integer invalidatedCount;
        private BigDecimal avgConditionScore;
        private Boolean globallyRestricted;
        private String statisticsText;

        public String getPatternCode() { return patternCode; }
        public void setPatternCode(String patternCode) { this.patternCode = patternCode; }


        public String getPatternName() { return patternName; }
        public void setPatternName(String patternName) { this.patternName = patternName; }


        public Integer getApplicableObjectCount() { return applicableObjectCount; }
        public void setApplicableObjectCount(Integer applicableObjectCount) { this.applicableObjectCount = applicableObjectCount; }


        public Integer getConditionMetCount() { return conditionMetCount; }
        public void setConditionMetCount(Integer conditionMetCount) { this.conditionMetCount = conditionMetCount; }


        public Integer getRiskVetoCount() { return riskVetoCount; }
        public void setRiskVetoCount(Integer riskVetoCount) { this.riskVetoCount = riskVetoCount; }


        public Integer getInvalidatedCount() { return invalidatedCount; }
        public void setInvalidatedCount(Integer invalidatedCount) { this.invalidatedCount = invalidatedCount; }


        public BigDecimal getAvgConditionScore() { return avgConditionScore; }
        public void setAvgConditionScore(BigDecimal avgConditionScore) { this.avgConditionScore = avgConditionScore; }


        public Boolean getGloballyRestricted() { return globallyRestricted; }
        public void setGloballyRestricted(Boolean globallyRestricted) { this.globallyRestricted = globallyRestricted; }


        public String getStatisticsText() { return statisticsText; }
        public void setStatisticsText(String statisticsText) { this.statisticsText = statisticsText; }

    }


    public static class PatternSignalVO {
        private Long signalId;
        private String patternCode;
        private String patternName;
        private String stockCode;
        private String stockName;
        private Long mainlineId;
        private String mainlineName;
        private String leaderType;
        private String emotionStage;
        private String conditionStatus;
        private BigDecimal conditionScore;
        private BigDecimal cycleAdmissionScore;
        private BigDecimal mainlineValidScore;
        private BigDecimal leaderPositionScore;
        private BigDecimal triggerScore;
        private BigDecimal backtestSupportScore;
        private Boolean riskVeto;
        private String riskVetoReason;
        private Boolean invalidated;
        private String invalidatedReason;
        private Boolean allowConditionMetDisplay;
        private String signalText;

        public Long getSignalId() { return signalId; }
        public void setSignalId(Long signalId) { this.signalId = signalId; }


        public String getPatternCode() { return patternCode; }
        public void setPatternCode(String patternCode) { this.patternCode = patternCode; }


        public String getPatternName() { return patternName; }
        public void setPatternName(String patternName) { this.patternName = patternName; }


        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getStockName() { return stockName; }
        public void setStockName(String stockName) { this.stockName = stockName; }


        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public String getLeaderType() { return leaderType; }
        public void setLeaderType(String leaderType) { this.leaderType = leaderType; }


        public String getEmotionStage() { return emotionStage; }
        public void setEmotionStage(String emotionStage) { this.emotionStage = emotionStage; }


        public String getConditionStatus() { return conditionStatus; }
        public void setConditionStatus(String conditionStatus) { this.conditionStatus = conditionStatus; }


        public BigDecimal getConditionScore() { return conditionScore; }
        public void setConditionScore(BigDecimal conditionScore) { this.conditionScore = conditionScore; }


        public BigDecimal getCycleAdmissionScore() { return cycleAdmissionScore; }
        public void setCycleAdmissionScore(BigDecimal cycleAdmissionScore) { this.cycleAdmissionScore = cycleAdmissionScore; }


        public BigDecimal getMainlineValidScore() { return mainlineValidScore; }
        public void setMainlineValidScore(BigDecimal mainlineValidScore) { this.mainlineValidScore = mainlineValidScore; }


        public BigDecimal getLeaderPositionScore() { return leaderPositionScore; }
        public void setLeaderPositionScore(BigDecimal leaderPositionScore) { this.leaderPositionScore = leaderPositionScore; }


        public BigDecimal getTriggerScore() { return triggerScore; }
        public void setTriggerScore(BigDecimal triggerScore) { this.triggerScore = triggerScore; }


        public BigDecimal getBacktestSupportScore() { return backtestSupportScore; }
        public void setBacktestSupportScore(BigDecimal backtestSupportScore) { this.backtestSupportScore = backtestSupportScore; }


        public Boolean getRiskVeto() { return riskVeto; }
        public void setRiskVeto(Boolean riskVeto) { this.riskVeto = riskVeto; }


        public String getRiskVetoReason() { return riskVetoReason; }
        public void setRiskVetoReason(String riskVetoReason) { this.riskVetoReason = riskVetoReason; }


        public Boolean getInvalidated() { return invalidated; }
        public void setInvalidated(Boolean invalidated) { this.invalidated = invalidated; }


        public String getInvalidatedReason() { return invalidatedReason; }
        public void setInvalidatedReason(String invalidatedReason) { this.invalidatedReason = invalidatedReason; }


        public Boolean getAllowConditionMetDisplay() { return allowConditionMetDisplay; }
        public void setAllowConditionMetDisplay(Boolean allowConditionMetDisplay) { this.allowConditionMetDisplay = allowConditionMetDisplay; }


        public String getSignalText() { return signalText; }
        public void setSignalText(String signalText) { this.signalText = signalText; }

    }


    public static class PatternStageMatrixVO {
        private String patternCode;
        private String stageCode;
        private String applicabilityLevel;
        private Boolean conditionMetAllowed;
        private Boolean riskConfirmRequired;
        private String matrixText;

        public String getPatternCode() { return patternCode; }
        public void setPatternCode(String patternCode) { this.patternCode = patternCode; }


        public String getStageCode() { return stageCode; }
        public void setStageCode(String stageCode) { this.stageCode = stageCode; }


        public String getApplicabilityLevel() { return applicabilityLevel; }
        public void setApplicabilityLevel(String applicabilityLevel) { this.applicabilityLevel = applicabilityLevel; }


        public Boolean getConditionMetAllowed() { return conditionMetAllowed; }
        public void setConditionMetAllowed(Boolean conditionMetAllowed) { this.conditionMetAllowed = conditionMetAllowed; }


        public Boolean getRiskConfirmRequired() { return riskConfirmRequired; }
        public void setRiskConfirmRequired(Boolean riskConfirmRequired) { this.riskConfirmRequired = riskConfirmRequired; }


        public String getMatrixText() { return matrixText; }
        public void setMatrixText(String matrixText) { this.matrixText = matrixText; }

    }


    public static class PatternBacktestSupportVO {
        private String patternCode;
        private String emotionStage;
        private String leaderType;
        private Integer sampleCount;
        private BigDecimal future3dAvgReturn;
        private BigDecimal winRate;
        private BigDecimal maxDrawdown;
        private BigDecimal backtestSupportScore;
        private String backtestText;

        public String getPatternCode() { return patternCode; }
        public void setPatternCode(String patternCode) { this.patternCode = patternCode; }


        public String getEmotionStage() { return emotionStage; }
        public void setEmotionStage(String emotionStage) { this.emotionStage = emotionStage; }


        public String getLeaderType() { return leaderType; }
        public void setLeaderType(String leaderType) { this.leaderType = leaderType; }


        public Integer getSampleCount() { return sampleCount; }
        public void setSampleCount(Integer sampleCount) { this.sampleCount = sampleCount; }


        public BigDecimal getFuture3dAvgReturn() { return future3dAvgReturn; }
        public void setFuture3dAvgReturn(BigDecimal future3dAvgReturn) { this.future3dAvgReturn = future3dAvgReturn; }


        public BigDecimal getWinRate() { return winRate; }
        public void setWinRate(BigDecimal winRate) { this.winRate = winRate; }


        public BigDecimal getMaxDrawdown() { return maxDrawdown; }
        public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }


        public BigDecimal getBacktestSupportScore() { return backtestSupportScore; }
        public void setBacktestSupportScore(BigDecimal backtestSupportScore) { this.backtestSupportScore = backtestSupportScore; }


        public String getBacktestText() { return backtestText; }
        public void setBacktestText(String backtestText) { this.backtestText = backtestText; }

    }

}
