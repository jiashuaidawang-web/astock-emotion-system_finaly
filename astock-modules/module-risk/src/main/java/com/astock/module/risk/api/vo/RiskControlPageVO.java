package com.astock.module.risk.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class RiskControlPageVO {
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private RiskControlOverviewVO overview;
    private RiskScoreBreakdownVO scoreBreakdown;
    private List<RiskSourceGroupVO> riskSourceGroups;
    private List<RiskSignalVO> riskSignals;
    private List<PatternRiskVetoVO> patternVetos;
    private List<PatternInvalidationVO> invalidations;
    private List<LeaderNegativeFeedbackVO> leaderFeedbacks;
    private List<MainlineRiskVO> mainlineRisks;
    private List<DataIntegrityRiskVO> dataIntegrityRisks;
    private List<RiskActionMatrixVO> actionMatrix;
    private List<HistoricalRiskSampleVO> historicalRiskSamples;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public RiskControlOverviewVO getOverview() { return overview; }
    public void setOverview(RiskControlOverviewVO overview) { this.overview = overview; }


    public RiskScoreBreakdownVO getScoreBreakdown() { return scoreBreakdown; }
    public void setScoreBreakdown(RiskScoreBreakdownVO scoreBreakdown) { this.scoreBreakdown = scoreBreakdown; }


    public List<RiskSourceGroupVO> getRiskSourceGroups() { return riskSourceGroups; }
    public void setRiskSourceGroups(List<RiskSourceGroupVO> riskSourceGroups) { this.riskSourceGroups = riskSourceGroups; }


    public List<RiskSignalVO> getRiskSignals() { return riskSignals; }
    public void setRiskSignals(List<RiskSignalVO> riskSignals) { this.riskSignals = riskSignals; }


    public List<PatternRiskVetoVO> getPatternVetos() { return patternVetos; }
    public void setPatternVetos(List<PatternRiskVetoVO> patternVetos) { this.patternVetos = patternVetos; }


    public List<PatternInvalidationVO> getInvalidations() { return invalidations; }
    public void setInvalidations(List<PatternInvalidationVO> invalidations) { this.invalidations = invalidations; }


    public List<LeaderNegativeFeedbackVO> getLeaderFeedbacks() { return leaderFeedbacks; }
    public void setLeaderFeedbacks(List<LeaderNegativeFeedbackVO> leaderFeedbacks) { this.leaderFeedbacks = leaderFeedbacks; }


    public List<MainlineRiskVO> getMainlineRisks() { return mainlineRisks; }
    public void setMainlineRisks(List<MainlineRiskVO> mainlineRisks) { this.mainlineRisks = mainlineRisks; }


    public List<DataIntegrityRiskVO> getDataIntegrityRisks() { return dataIntegrityRisks; }
    public void setDataIntegrityRisks(List<DataIntegrityRiskVO> dataIntegrityRisks) { this.dataIntegrityRisks = dataIntegrityRisks; }


    public List<RiskActionMatrixVO> getActionMatrix() { return actionMatrix; }
    public void setActionMatrix(List<RiskActionMatrixVO> actionMatrix) { this.actionMatrix = actionMatrix; }


    public List<HistoricalRiskSampleVO> getHistoricalRiskSamples() { return historicalRiskSamples; }
    public void setHistoricalRiskSamples(List<HistoricalRiskSampleVO> historicalRiskSamples) { this.historicalRiskSamples = historicalRiskSamples; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class RiskControlOverviewVO {
        private String riskLevel;
        private BigDecimal riskScore;
        private String riskAction;
        private String emotionStage;
        private Boolean retreatStopTriggered;
        private Boolean climaxNoChaseTriggered;
        private Boolean oneVoteVetoTriggered;
        private Integer totalRiskSignalCount;
        private Integer vetoedPatternCount;
        private String overviewText;

        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public BigDecimal getRiskScore() { return riskScore; }
        public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }


        public String getRiskAction() { return riskAction; }
        public void setRiskAction(String riskAction) { this.riskAction = riskAction; }


        public String getEmotionStage() { return emotionStage; }
        public void setEmotionStage(String emotionStage) { this.emotionStage = emotionStage; }


        public Boolean getRetreatStopTriggered() { return retreatStopTriggered; }
        public void setRetreatStopTriggered(Boolean retreatStopTriggered) { this.retreatStopTriggered = retreatStopTriggered; }


        public Boolean getClimaxNoChaseTriggered() { return climaxNoChaseTriggered; }
        public void setClimaxNoChaseTriggered(Boolean climaxNoChaseTriggered) { this.climaxNoChaseTriggered = climaxNoChaseTriggered; }


        public Boolean getOneVoteVetoTriggered() { return oneVoteVetoTriggered; }
        public void setOneVoteVetoTriggered(Boolean oneVoteVetoTriggered) { this.oneVoteVetoTriggered = oneVoteVetoTriggered; }


        public Integer getTotalRiskSignalCount() { return totalRiskSignalCount; }
        public void setTotalRiskSignalCount(Integer totalRiskSignalCount) { this.totalRiskSignalCount = totalRiskSignalCount; }


        public Integer getVetoedPatternCount() { return vetoedPatternCount; }
        public void setVetoedPatternCount(Integer vetoedPatternCount) { this.vetoedPatternCount = vetoedPatternCount; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class RiskScoreBreakdownVO {
        private BigDecimal riskScore;
        private BigDecimal emotionCycleRiskScore;
        private BigDecimal lossEffectRiskScore;
        private BigDecimal limitEcoRiskScore;
        private BigDecimal leaderFeedbackRiskScore;
        private BigDecimal mainlineDecayRiskScore;
        private BigDecimal indexFundRiskScore;
        private BigDecimal dataIntegrityRiskScore;
        private String formulaText;

        public BigDecimal getRiskScore() { return riskScore; }
        public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }


        public BigDecimal getEmotionCycleRiskScore() { return emotionCycleRiskScore; }
        public void setEmotionCycleRiskScore(BigDecimal emotionCycleRiskScore) { this.emotionCycleRiskScore = emotionCycleRiskScore; }


        public BigDecimal getLossEffectRiskScore() { return lossEffectRiskScore; }
        public void setLossEffectRiskScore(BigDecimal lossEffectRiskScore) { this.lossEffectRiskScore = lossEffectRiskScore; }


        public BigDecimal getLimitEcoRiskScore() { return limitEcoRiskScore; }
        public void setLimitEcoRiskScore(BigDecimal limitEcoRiskScore) { this.limitEcoRiskScore = limitEcoRiskScore; }


        public BigDecimal getLeaderFeedbackRiskScore() { return leaderFeedbackRiskScore; }
        public void setLeaderFeedbackRiskScore(BigDecimal leaderFeedbackRiskScore) { this.leaderFeedbackRiskScore = leaderFeedbackRiskScore; }


        public BigDecimal getMainlineDecayRiskScore() { return mainlineDecayRiskScore; }
        public void setMainlineDecayRiskScore(BigDecimal mainlineDecayRiskScore) { this.mainlineDecayRiskScore = mainlineDecayRiskScore; }


        public BigDecimal getIndexFundRiskScore() { return indexFundRiskScore; }
        public void setIndexFundRiskScore(BigDecimal indexFundRiskScore) { this.indexFundRiskScore = indexFundRiskScore; }


        public BigDecimal getDataIntegrityRiskScore() { return dataIntegrityRiskScore; }
        public void setDataIntegrityRiskScore(BigDecimal dataIntegrityRiskScore) { this.dataIntegrityRiskScore = dataIntegrityRiskScore; }


        public String getFormulaText() { return formulaText; }
        public void setFormulaText(String formulaText) { this.formulaText = formulaText; }

    }


    public static class RiskSourceGroupVO {
        private String riskSource;
        private BigDecimal sourceRiskScore;
        private String riskLevel;
        private Integer signalCount;
        private Boolean impactPatternSignal;
        private String groupText;

        public String getRiskSource() { return riskSource; }
        public void setRiskSource(String riskSource) { this.riskSource = riskSource; }


        public BigDecimal getSourceRiskScore() { return sourceRiskScore; }
        public void setSourceRiskScore(BigDecimal sourceRiskScore) { this.sourceRiskScore = sourceRiskScore; }


        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public Integer getSignalCount() { return signalCount; }
        public void setSignalCount(Integer signalCount) { this.signalCount = signalCount; }


        public Boolean getImpactPatternSignal() { return impactPatternSignal; }
        public void setImpactPatternSignal(Boolean impactPatternSignal) { this.impactPatternSignal = impactPatternSignal; }


        public String getGroupText() { return groupText; }
        public void setGroupText(String groupText) { this.groupText = groupText; }

    }


    public static class RiskSignalVO {
        private Long riskSignalId;
        private String riskCode;
        private String riskName;
        private String riskSource;
        private String signalLevel;
        private String riskLevel;
        private BigDecimal riskScore;
        private String riskAction;
        private Boolean oneVoteVeto;
        private String riskText;
        private List<String> evidences;
        private List<String> impacts;

        public Long getRiskSignalId() { return riskSignalId; }
        public void setRiskSignalId(Long riskSignalId) { this.riskSignalId = riskSignalId; }


        public String getRiskCode() { return riskCode; }
        public void setRiskCode(String riskCode) { this.riskCode = riskCode; }


        public String getRiskName() { return riskName; }
        public void setRiskName(String riskName) { this.riskName = riskName; }


        public String getRiskSource() { return riskSource; }
        public void setRiskSource(String riskSource) { this.riskSource = riskSource; }


        public String getSignalLevel() { return signalLevel; }
        public void setSignalLevel(String signalLevel) { this.signalLevel = signalLevel; }


        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public BigDecimal getRiskScore() { return riskScore; }
        public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }


        public String getRiskAction() { return riskAction; }
        public void setRiskAction(String riskAction) { this.riskAction = riskAction; }


        public Boolean getOneVoteVeto() { return oneVoteVeto; }
        public void setOneVoteVeto(Boolean oneVoteVeto) { this.oneVoteVeto = oneVoteVeto; }


        public String getRiskText() { return riskText; }
        public void setRiskText(String riskText) { this.riskText = riskText; }


        public List<String> getEvidences() { return evidences; }
        public void setEvidences(List<String> evidences) { this.evidences = evidences; }


        public List<String> getImpacts() { return impacts; }
        public void setImpacts(List<String> impacts) { this.impacts = impacts; }

    }


    public static class PatternRiskVetoVO {
        private Long vetoId;
        private Long signalId;
        private String patternCode;
        private String stockCode;
        private String riskCode;
        private String riskLevel;
        private BigDecimal riskScore;
        private String riskAction;
        private Boolean oneVoteVeto;
        private String vetoReason;

        public Long getVetoId() { return vetoId; }
        public void setVetoId(Long vetoId) { this.vetoId = vetoId; }


        public Long getSignalId() { return signalId; }
        public void setSignalId(Long signalId) { this.signalId = signalId; }


        public String getPatternCode() { return patternCode; }
        public void setPatternCode(String patternCode) { this.patternCode = patternCode; }


        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getRiskCode() { return riskCode; }
        public void setRiskCode(String riskCode) { this.riskCode = riskCode; }


        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public BigDecimal getRiskScore() { return riskScore; }
        public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }


        public String getRiskAction() { return riskAction; }
        public void setRiskAction(String riskAction) { this.riskAction = riskAction; }


        public Boolean getOneVoteVeto() { return oneVoteVeto; }
        public void setOneVoteVeto(Boolean oneVoteVeto) { this.oneVoteVeto = oneVoteVeto; }


        public String getVetoReason() { return vetoReason; }
        public void setVetoReason(String vetoReason) { this.vetoReason = vetoReason; }

    }


    public static class PatternInvalidationVO {
        private Long invalidationId;
        private Long signalId;
        private String patternCode;
        private String stockCode;
        private String invalidationType;
        private String invalidationReason;
        private Boolean savedAsFailureCase;

        public Long getInvalidationId() { return invalidationId; }
        public void setInvalidationId(Long invalidationId) { this.invalidationId = invalidationId; }


        public Long getSignalId() { return signalId; }
        public void setSignalId(Long signalId) { this.signalId = signalId; }


        public String getPatternCode() { return patternCode; }
        public void setPatternCode(String patternCode) { this.patternCode = patternCode; }


        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getInvalidationType() { return invalidationType; }
        public void setInvalidationType(String invalidationType) { this.invalidationType = invalidationType; }


        public String getInvalidationReason() { return invalidationReason; }
        public void setInvalidationReason(String invalidationReason) { this.invalidationReason = invalidationReason; }


        public Boolean getSavedAsFailureCase() { return savedAsFailureCase; }
        public void setSavedAsFailureCase(Boolean savedAsFailureCase) { this.savedAsFailureCase = savedAsFailureCase; }

    }


    public static class LeaderNegativeFeedbackVO {
        private String stockCode;
        private String stockName;
        private String leaderType;
        private BigDecimal negativeFeedbackScore;
        private Boolean triggerRiskControl;
        private String feedbackText;

        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getStockName() { return stockName; }
        public void setStockName(String stockName) { this.stockName = stockName; }


        public String getLeaderType() { return leaderType; }
        public void setLeaderType(String leaderType) { this.leaderType = leaderType; }


        public BigDecimal getNegativeFeedbackScore() { return negativeFeedbackScore; }
        public void setNegativeFeedbackScore(BigDecimal negativeFeedbackScore) { this.negativeFeedbackScore = negativeFeedbackScore; }


        public Boolean getTriggerRiskControl() { return triggerRiskControl; }
        public void setTriggerRiskControl(Boolean triggerRiskControl) { this.triggerRiskControl = triggerRiskControl; }


        public String getFeedbackText() { return feedbackText; }
        public void setFeedbackText(String feedbackText) { this.feedbackText = feedbackText; }

    }


    public static class MainlineRiskVO {
        private Long mainlineId;
        private String mainlineName;
        private String riskType;
        private String riskLevel;
        private BigDecimal riskScore;
        private String riskText;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public String getRiskType() { return riskType; }
        public void setRiskType(String riskType) { this.riskType = riskType; }


        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public BigDecimal getRiskScore() { return riskScore; }
        public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }


        public String getRiskText() { return riskText; }
        public void setRiskText(String riskText) { this.riskText = riskText; }

    }


    public static class DataIntegrityRiskVO {
        private String dataDomain;
        private String checkStatus;
        private Boolean critical;
        private BigDecimal completenessRatio;
        private String dataRiskText;

        public String getDataDomain() { return dataDomain; }
        public void setDataDomain(String dataDomain) { this.dataDomain = dataDomain; }


        public String getCheckStatus() { return checkStatus; }
        public void setCheckStatus(String checkStatus) { this.checkStatus = checkStatus; }


        public Boolean getCritical() { return critical; }
        public void setCritical(Boolean critical) { this.critical = critical; }


        public BigDecimal getCompletenessRatio() { return completenessRatio; }
        public void setCompletenessRatio(BigDecimal completenessRatio) { this.completenessRatio = completenessRatio; }


        public String getDataRiskText() { return dataRiskText; }
        public void setDataRiskText(String dataRiskText) { this.dataRiskText = dataRiskText; }

    }


    public static class RiskActionMatrixVO {
        private String riskAction;
        private String impactObjectType;
        private Boolean forbidConditionMetDisplay;
        private Boolean triggerRiskVeto;
        private Boolean stopObserving;
        private String actionText;

        public String getRiskAction() { return riskAction; }
        public void setRiskAction(String riskAction) { this.riskAction = riskAction; }


        public String getImpactObjectType() { return impactObjectType; }
        public void setImpactObjectType(String impactObjectType) { this.impactObjectType = impactObjectType; }


        public Boolean getForbidConditionMetDisplay() { return forbidConditionMetDisplay; }
        public void setForbidConditionMetDisplay(Boolean forbidConditionMetDisplay) { this.forbidConditionMetDisplay = forbidConditionMetDisplay; }


        public Boolean getTriggerRiskVeto() { return triggerRiskVeto; }
        public void setTriggerRiskVeto(Boolean triggerRiskVeto) { this.triggerRiskVeto = triggerRiskVeto; }


        public Boolean getStopObserving() { return stopObserving; }
        public void setStopObserving(Boolean stopObserving) { this.stopObserving = stopObserving; }


        public String getActionText() { return actionText; }
        public void setActionText(String actionText) { this.actionText = actionText; }

    }


    public static class HistoricalRiskSampleVO {
        private Long sampleId;
        private LocalDate tradeDate;
        private String emotionStage;
        private String riskLevel;
        private BigDecimal riskSimilarityScore;
        private BigDecimal future3dReturn;
        private BigDecimal maxDrawdown;
        private String sampleText;

        public Long getSampleId() { return sampleId; }
        public void setSampleId(Long sampleId) { this.sampleId = sampleId; }


        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


        public String getEmotionStage() { return emotionStage; }
        public void setEmotionStage(String emotionStage) { this.emotionStage = emotionStage; }


        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public BigDecimal getRiskSimilarityScore() { return riskSimilarityScore; }
        public void setRiskSimilarityScore(BigDecimal riskSimilarityScore) { this.riskSimilarityScore = riskSimilarityScore; }


        public BigDecimal getFuture3dReturn() { return future3dReturn; }
        public void setFuture3dReturn(BigDecimal future3dReturn) { this.future3dReturn = future3dReturn; }


        public BigDecimal getMaxDrawdown() { return maxDrawdown; }
        public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }


        public String getSampleText() { return sampleText; }
        public void setSampleText(String sampleText) { this.sampleText = sampleText; }

    }

}
