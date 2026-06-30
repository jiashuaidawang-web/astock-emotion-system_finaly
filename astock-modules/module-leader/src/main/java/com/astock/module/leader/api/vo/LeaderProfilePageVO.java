package com.astock.module.leader.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class LeaderProfilePageVO {
    private LocalDate tradeDate;
    private String stockCode;
    private String stockName;
    private Boolean dataComplete;
    private String dataStatusText;
    private LeaderIdentityVO identity;
    private LeaderScoreBreakdownVO scoreBreakdown;
    private LeaderMarketDataVO marketData;
    private LeaderMainlineRelationVO mainlineRelation;
    private LeaderBoardStructureVO boardStructure;
    private LeaderTrendStructureVO trendStructure;
    private LeaderDriveAnalysisVO driveAnalysis;
    private LeaderNegativeFeedbackAnalysisVO negativeFeedback;
    private List<LeaderLifecyclePointVO> lifecycle;
    private List<LeaderRelatedPatternSignalVO> relatedPatternSignals;
    private List<LeaderRelatedRiskSignalVO> relatedRiskSignals;
    private List<HistoricalLeaderSampleVO> similarLeaderSamples;
    private LeaderEvidenceChainVO evidenceChain;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public String getStockCode() { return stockCode; }
    public void setStockCode(String stockCode) { this.stockCode = stockCode; }


    public String getStockName() { return stockName; }
    public void setStockName(String stockName) { this.stockName = stockName; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public LeaderIdentityVO getIdentity() { return identity; }
    public void setIdentity(LeaderIdentityVO identity) { this.identity = identity; }


    public LeaderScoreBreakdownVO getScoreBreakdown() { return scoreBreakdown; }
    public void setScoreBreakdown(LeaderScoreBreakdownVO scoreBreakdown) { this.scoreBreakdown = scoreBreakdown; }


    public LeaderMarketDataVO getMarketData() { return marketData; }
    public void setMarketData(LeaderMarketDataVO marketData) { this.marketData = marketData; }


    public LeaderMainlineRelationVO getMainlineRelation() { return mainlineRelation; }
    public void setMainlineRelation(LeaderMainlineRelationVO mainlineRelation) { this.mainlineRelation = mainlineRelation; }


    public LeaderBoardStructureVO getBoardStructure() { return boardStructure; }
    public void setBoardStructure(LeaderBoardStructureVO boardStructure) { this.boardStructure = boardStructure; }


    public LeaderTrendStructureVO getTrendStructure() { return trendStructure; }
    public void setTrendStructure(LeaderTrendStructureVO trendStructure) { this.trendStructure = trendStructure; }


    public LeaderDriveAnalysisVO getDriveAnalysis() { return driveAnalysis; }
    public void setDriveAnalysis(LeaderDriveAnalysisVO driveAnalysis) { this.driveAnalysis = driveAnalysis; }


    public LeaderNegativeFeedbackAnalysisVO getNegativeFeedback() { return negativeFeedback; }
    public void setNegativeFeedback(LeaderNegativeFeedbackAnalysisVO negativeFeedback) { this.negativeFeedback = negativeFeedback; }


    public List<LeaderLifecyclePointVO> getLifecycle() { return lifecycle; }
    public void setLifecycle(List<LeaderLifecyclePointVO> lifecycle) { this.lifecycle = lifecycle; }


    public List<LeaderRelatedPatternSignalVO> getRelatedPatternSignals() { return relatedPatternSignals; }
    public void setRelatedPatternSignals(List<LeaderRelatedPatternSignalVO> relatedPatternSignals) { this.relatedPatternSignals = relatedPatternSignals; }


    public List<LeaderRelatedRiskSignalVO> getRelatedRiskSignals() { return relatedRiskSignals; }
    public void setRelatedRiskSignals(List<LeaderRelatedRiskSignalVO> relatedRiskSignals) { this.relatedRiskSignals = relatedRiskSignals; }


    public List<HistoricalLeaderSampleVO> getSimilarLeaderSamples() { return similarLeaderSamples; }
    public void setSimilarLeaderSamples(List<HistoricalLeaderSampleVO> similarLeaderSamples) { this.similarLeaderSamples = similarLeaderSamples; }


    public LeaderEvidenceChainVO getEvidenceChain() { return evidenceChain; }
    public void setEvidenceChain(LeaderEvidenceChainVO evidenceChain) { this.evidenceChain = evidenceChain; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class LeaderIdentityVO {
        private String leaderType;
        private String leaderStatus;
        private String roleInMainline;
        private Boolean inPatternWatchPool;
        private Boolean riskVeto;
        private String identityText;

        public String getLeaderType() { return leaderType; }
        public void setLeaderType(String leaderType) { this.leaderType = leaderType; }


        public String getLeaderStatus() { return leaderStatus; }
        public void setLeaderStatus(String leaderStatus) { this.leaderStatus = leaderStatus; }


        public String getRoleInMainline() { return roleInMainline; }
        public void setRoleInMainline(String roleInMainline) { this.roleInMainline = roleInMainline; }


        public Boolean getInPatternWatchPool() { return inPatternWatchPool; }
        public void setInPatternWatchPool(Boolean inPatternWatchPool) { this.inPatternWatchPool = inPatternWatchPool; }


        public Boolean getRiskVeto() { return riskVeto; }
        public void setRiskVeto(Boolean riskVeto) { this.riskVeto = riskVeto; }


        public String getIdentityText() { return identityText; }
        public void setIdentityText(String identityText) { this.identityText = identityText; }

    }


    public static class LeaderScoreBreakdownVO {
        private BigDecimal leaderScore;
        private BigDecimal recognitionScore;
        private BigDecimal mainlineRelationScore;
        private BigDecimal driveScore;
        private BigDecimal strengthScore;
        private BigDecimal supportScore;
        private BigDecimal continuityScore;
        private BigDecimal negativeFeedbackScore;

        public BigDecimal getLeaderScore() { return leaderScore; }
        public void setLeaderScore(BigDecimal leaderScore) { this.leaderScore = leaderScore; }


        public BigDecimal getRecognitionScore() { return recognitionScore; }
        public void setRecognitionScore(BigDecimal recognitionScore) { this.recognitionScore = recognitionScore; }


        public BigDecimal getMainlineRelationScore() { return mainlineRelationScore; }
        public void setMainlineRelationScore(BigDecimal mainlineRelationScore) { this.mainlineRelationScore = mainlineRelationScore; }


        public BigDecimal getDriveScore() { return driveScore; }
        public void setDriveScore(BigDecimal driveScore) { this.driveScore = driveScore; }


        public BigDecimal getStrengthScore() { return strengthScore; }
        public void setStrengthScore(BigDecimal strengthScore) { this.strengthScore = strengthScore; }


        public BigDecimal getSupportScore() { return supportScore; }
        public void setSupportScore(BigDecimal supportScore) { this.supportScore = supportScore; }


        public BigDecimal getContinuityScore() { return continuityScore; }
        public void setContinuityScore(BigDecimal continuityScore) { this.continuityScore = continuityScore; }


        public BigDecimal getNegativeFeedbackScore() { return negativeFeedbackScore; }
        public void setNegativeFeedbackScore(BigDecimal negativeFeedbackScore) { this.negativeFeedbackScore = negativeFeedbackScore; }

    }


    public static class LeaderMarketDataVO {
        private BigDecimal closePrice;
        private BigDecimal pctChange;
        private BigDecimal turnoverAmount;
        private BigDecimal turnoverRate;
        private BigDecimal volumeRatio;

        public BigDecimal getClosePrice() { return closePrice; }
        public void setClosePrice(BigDecimal closePrice) { this.closePrice = closePrice; }


        public BigDecimal getPctChange() { return pctChange; }
        public void setPctChange(BigDecimal pctChange) { this.pctChange = pctChange; }


        public BigDecimal getTurnoverAmount() { return turnoverAmount; }
        public void setTurnoverAmount(BigDecimal turnoverAmount) { this.turnoverAmount = turnoverAmount; }


        public BigDecimal getTurnoverRate() { return turnoverRate; }
        public void setTurnoverRate(BigDecimal turnoverRate) { this.turnoverRate = turnoverRate; }


        public BigDecimal getVolumeRatio() { return volumeRatio; }
        public void setVolumeRatio(BigDecimal volumeRatio) { this.volumeRatio = volumeRatio; }

    }


    public static class LeaderMainlineRelationVO {
        private Long mainlineId;
        private String mainlineName;
        private String lifecycleStage;
        private BigDecimal relationScore;
        private String relationText;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public String getLifecycleStage() { return lifecycleStage; }
        public void setLifecycleStage(String lifecycleStage) { this.lifecycleStage = lifecycleStage; }


        public BigDecimal getRelationScore() { return relationScore; }
        public void setRelationScore(BigDecimal relationScore) { this.relationScore = relationScore; }


        public String getRelationText() { return relationText; }
        public void setRelationText(String relationText) { this.relationText = relationText; }

    }


    public static class LeaderBoardStructureVO {
        private Integer boardHeight;
        private Boolean limitUp;
        private Boolean brokenBoard;
        private Boolean reversalBoard;
        private String boardText;

        public Integer getBoardHeight() { return boardHeight; }
        public void setBoardHeight(Integer boardHeight) { this.boardHeight = boardHeight; }


        public Boolean getLimitUp() { return limitUp; }
        public void setLimitUp(Boolean limitUp) { this.limitUp = limitUp; }


        public Boolean getBrokenBoard() { return brokenBoard; }
        public void setBrokenBoard(Boolean brokenBoard) { this.brokenBoard = brokenBoard; }


        public Boolean getReversalBoard() { return reversalBoard; }
        public void setReversalBoard(Boolean reversalBoard) { this.reversalBoard = reversalBoard; }


        public String getBoardText() { return boardText; }
        public void setBoardText(String boardText) { this.boardText = boardText; }

    }


    public static class LeaderTrendStructureVO {
        private String trendLeaderType;
        private String trendPosition;
        private BigDecimal trendStrengthScore;
        private Boolean trendBroken;
        private String trendText;

        public String getTrendLeaderType() { return trendLeaderType; }
        public void setTrendLeaderType(String trendLeaderType) { this.trendLeaderType = trendLeaderType; }


        public String getTrendPosition() { return trendPosition; }
        public void setTrendPosition(String trendPosition) { this.trendPosition = trendPosition; }


        public BigDecimal getTrendStrengthScore() { return trendStrengthScore; }
        public void setTrendStrengthScore(BigDecimal trendStrengthScore) { this.trendStrengthScore = trendStrengthScore; }


        public Boolean getTrendBroken() { return trendBroken; }
        public void setTrendBroken(Boolean trendBroken) { this.trendBroken = trendBroken; }


        public String getTrendText() { return trendText; }
        public void setTrendText(String trendText) { this.trendText = trendText; }

    }


    public static class LeaderDriveAnalysisVO {
        private BigDecimal leaderDriveScore;
        private BigDecimal sectorDriveScore;
        private BigDecimal mainlineDriveScore;
        private BigDecimal emotionDriveScore;
        private BigDecimal fundDriveScore;
        private String driveText;

        public BigDecimal getLeaderDriveScore() { return leaderDriveScore; }
        public void setLeaderDriveScore(BigDecimal leaderDriveScore) { this.leaderDriveScore = leaderDriveScore; }


        public BigDecimal getSectorDriveScore() { return sectorDriveScore; }
        public void setSectorDriveScore(BigDecimal sectorDriveScore) { this.sectorDriveScore = sectorDriveScore; }


        public BigDecimal getMainlineDriveScore() { return mainlineDriveScore; }
        public void setMainlineDriveScore(BigDecimal mainlineDriveScore) { this.mainlineDriveScore = mainlineDriveScore; }


        public BigDecimal getEmotionDriveScore() { return emotionDriveScore; }
        public void setEmotionDriveScore(BigDecimal emotionDriveScore) { this.emotionDriveScore = emotionDriveScore; }


        public BigDecimal getFundDriveScore() { return fundDriveScore; }
        public void setFundDriveScore(BigDecimal fundDriveScore) { this.fundDriveScore = fundDriveScore; }


        public String getDriveText() { return driveText; }
        public void setDriveText(String driveText) { this.driveText = driveText; }

    }


    public static class LeaderNegativeFeedbackAnalysisVO {
        private BigDecimal negativeFeedbackScore;
        private Boolean brokenBoard;
        private Boolean limitDown;
        private Boolean impactMainline;
        private Boolean impactEmotionCycle;
        private String feedbackText;

        public BigDecimal getNegativeFeedbackScore() { return negativeFeedbackScore; }
        public void setNegativeFeedbackScore(BigDecimal negativeFeedbackScore) { this.negativeFeedbackScore = negativeFeedbackScore; }


        public Boolean getBrokenBoard() { return brokenBoard; }
        public void setBrokenBoard(Boolean brokenBoard) { this.brokenBoard = brokenBoard; }


        public Boolean getLimitDown() { return limitDown; }
        public void setLimitDown(Boolean limitDown) { this.limitDown = limitDown; }


        public Boolean getImpactMainline() { return impactMainline; }
        public void setImpactMainline(Boolean impactMainline) { this.impactMainline = impactMainline; }


        public Boolean getImpactEmotionCycle() { return impactEmotionCycle; }
        public void setImpactEmotionCycle(Boolean impactEmotionCycle) { this.impactEmotionCycle = impactEmotionCycle; }


        public String getFeedbackText() { return feedbackText; }
        public void setFeedbackText(String feedbackText) { this.feedbackText = feedbackText; }

    }


    public static class LeaderLifecyclePointVO {
        private LocalDate tradeDate;
        private String leaderType;
        private String leaderStatus;
        private BigDecimal leaderScore;
        private String pointText;

        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


        public String getLeaderType() { return leaderType; }
        public void setLeaderType(String leaderType) { this.leaderType = leaderType; }


        public String getLeaderStatus() { return leaderStatus; }
        public void setLeaderStatus(String leaderStatus) { this.leaderStatus = leaderStatus; }


        public BigDecimal getLeaderScore() { return leaderScore; }
        public void setLeaderScore(BigDecimal leaderScore) { this.leaderScore = leaderScore; }


        public String getPointText() { return pointText; }
        public void setPointText(String pointText) { this.pointText = pointText; }

    }


    public static class LeaderRelatedPatternSignalVO {
        private Long signalId;
        private String patternCode;
        private String conditionStatus;
        private BigDecimal conditionScore;
        private Boolean riskVeto;

        public Long getSignalId() { return signalId; }
        public void setSignalId(Long signalId) { this.signalId = signalId; }


        public String getPatternCode() { return patternCode; }
        public void setPatternCode(String patternCode) { this.patternCode = patternCode; }


        public String getConditionStatus() { return conditionStatus; }
        public void setConditionStatus(String conditionStatus) { this.conditionStatus = conditionStatus; }


        public BigDecimal getConditionScore() { return conditionScore; }
        public void setConditionScore(BigDecimal conditionScore) { this.conditionScore = conditionScore; }


        public Boolean getRiskVeto() { return riskVeto; }
        public void setRiskVeto(Boolean riskVeto) { this.riskVeto = riskVeto; }

    }


    public static class LeaderRelatedRiskSignalVO {
        private Long riskSignalId;
        private String riskCode;
        private String riskLevel;
        private BigDecimal riskScore;
        private String riskText;

        public Long getRiskSignalId() { return riskSignalId; }
        public void setRiskSignalId(Long riskSignalId) { this.riskSignalId = riskSignalId; }


        public String getRiskCode() { return riskCode; }
        public void setRiskCode(String riskCode) { this.riskCode = riskCode; }


        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public BigDecimal getRiskScore() { return riskScore; }
        public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }


        public String getRiskText() { return riskText; }
        public void setRiskText(String riskText) { this.riskText = riskText; }

    }


    public static class HistoricalLeaderSampleVO {
        private Long sampleId;
        private LocalDate tradeDate;
        private String historicalStockName;
        private String leaderType;
        private BigDecimal similarityScore;
        private BigDecimal future3dReturn;
        private BigDecimal maxDrawdown;

        public Long getSampleId() { return sampleId; }
        public void setSampleId(Long sampleId) { this.sampleId = sampleId; }


        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


        public String getHistoricalStockName() { return historicalStockName; }
        public void setHistoricalStockName(String historicalStockName) { this.historicalStockName = historicalStockName; }


        public String getLeaderType() { return leaderType; }
        public void setLeaderType(String leaderType) { this.leaderType = leaderType; }


        public BigDecimal getSimilarityScore() { return similarityScore; }
        public void setSimilarityScore(BigDecimal similarityScore) { this.similarityScore = similarityScore; }


        public BigDecimal getFuture3dReturn() { return future3dReturn; }
        public void setFuture3dReturn(BigDecimal future3dReturn) { this.future3dReturn = future3dReturn; }


        public BigDecimal getMaxDrawdown() { return maxDrawdown; }
        public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }

    }


    public static class LeaderEvidenceChainVO {
        private List<String> identityEvidences;
        private List<String> driveEvidences;
        private List<String> riskEvidences;
        private String evidenceSummary;

        public List<String> getIdentityEvidences() { return identityEvidences; }
        public void setIdentityEvidences(List<String> identityEvidences) { this.identityEvidences = identityEvidences; }


        public List<String> getDriveEvidences() { return driveEvidences; }
        public void setDriveEvidences(List<String> driveEvidences) { this.driveEvidences = driveEvidences; }


        public List<String> getRiskEvidences() { return riskEvidences; }
        public void setRiskEvidences(List<String> riskEvidences) { this.riskEvidences = riskEvidences; }


        public String getEvidenceSummary() { return evidenceSummary; }
        public void setEvidenceSummary(String evidenceSummary) { this.evidenceSummary = evidenceSummary; }

    }

}
