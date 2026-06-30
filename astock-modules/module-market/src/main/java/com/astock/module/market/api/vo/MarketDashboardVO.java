package com.astock.module.market.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class MarketDashboardVO {
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private EmotionStageSummaryVO emotionStage;
    private RiskSummaryVO riskSummary;
    private MarketBreadthVO marketBreadth;
    private LimitUpDownEcoVO limitUpDownEco;
    private TurnoverSummaryVO turnoverSummary;
    private HistoricalSimilaritySummaryVO similaritySummary;
    private List<MainlineBriefVO> topMainlines;
    private List<LeaderBriefVO> leaderWatchList;
    private PatternSignalSummaryVO patternSignalSummary;
    private RiskVetoSummaryVO riskVetoSummary;
    private String summaryText;
    private List<String> keyEvidences;
    private List<String> keyRisks;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public EmotionStageSummaryVO getEmotionStage() { return emotionStage; }
    public void setEmotionStage(EmotionStageSummaryVO emotionStage) { this.emotionStage = emotionStage; }


    public RiskSummaryVO getRiskSummary() { return riskSummary; }
    public void setRiskSummary(RiskSummaryVO riskSummary) { this.riskSummary = riskSummary; }


    public MarketBreadthVO getMarketBreadth() { return marketBreadth; }
    public void setMarketBreadth(MarketBreadthVO marketBreadth) { this.marketBreadth = marketBreadth; }


    public LimitUpDownEcoVO getLimitUpDownEco() { return limitUpDownEco; }
    public void setLimitUpDownEco(LimitUpDownEcoVO limitUpDownEco) { this.limitUpDownEco = limitUpDownEco; }


    public TurnoverSummaryVO getTurnoverSummary() { return turnoverSummary; }
    public void setTurnoverSummary(TurnoverSummaryVO turnoverSummary) { this.turnoverSummary = turnoverSummary; }


    public HistoricalSimilaritySummaryVO getSimilaritySummary() { return similaritySummary; }
    public void setSimilaritySummary(HistoricalSimilaritySummaryVO similaritySummary) { this.similaritySummary = similaritySummary; }


    public List<MainlineBriefVO> getTopMainlines() { return topMainlines; }
    public void setTopMainlines(List<MainlineBriefVO> topMainlines) { this.topMainlines = topMainlines; }


    public List<LeaderBriefVO> getLeaderWatchList() { return leaderWatchList; }
    public void setLeaderWatchList(List<LeaderBriefVO> leaderWatchList) { this.leaderWatchList = leaderWatchList; }


    public PatternSignalSummaryVO getPatternSignalSummary() { return patternSignalSummary; }
    public void setPatternSignalSummary(PatternSignalSummaryVO patternSignalSummary) { this.patternSignalSummary = patternSignalSummary; }


    public RiskVetoSummaryVO getRiskVetoSummary() { return riskVetoSummary; }
    public void setRiskVetoSummary(RiskVetoSummaryVO riskVetoSummary) { this.riskVetoSummary = riskVetoSummary; }


    public String getSummaryText() { return summaryText; }
    public void setSummaryText(String summaryText) { this.summaryText = summaryText; }


    public List<String> getKeyEvidences() { return keyEvidences; }
    public void setKeyEvidences(List<String> keyEvidences) { this.keyEvidences = keyEvidences; }


    public List<String> getKeyRisks() { return keyRisks; }
    public void setKeyRisks(List<String> keyRisks) { this.keyRisks = keyRisks; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class EmotionStageSummaryVO {
        private String stageCode;
        private String stageName;
        private BigDecimal confidence;
        private String secondCandidateStage;
        private String thirdCandidateStage;
        private String stageText;

        public String getStageCode() { return stageCode; }
        public void setStageCode(String stageCode) { this.stageCode = stageCode; }


        public String getStageName() { return stageName; }
        public void setStageName(String stageName) { this.stageName = stageName; }


        public BigDecimal getConfidence() { return confidence; }
        public void setConfidence(BigDecimal confidence) { this.confidence = confidence; }


        public String getSecondCandidateStage() { return secondCandidateStage; }
        public void setSecondCandidateStage(String secondCandidateStage) { this.secondCandidateStage = secondCandidateStage; }


        public String getThirdCandidateStage() { return thirdCandidateStage; }
        public void setThirdCandidateStage(String thirdCandidateStage) { this.thirdCandidateStage = thirdCandidateStage; }


        public String getStageText() { return stageText; }
        public void setStageText(String stageText) { this.stageText = stageText; }

    }


    public static class RiskSummaryVO {
        private String riskLevel;
        private BigDecimal riskScore;
        private String riskAction;
        private Boolean oneVoteVetoTriggered;
        private String riskText;

        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public BigDecimal getRiskScore() { return riskScore; }
        public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }


        public String getRiskAction() { return riskAction; }
        public void setRiskAction(String riskAction) { this.riskAction = riskAction; }


        public Boolean getOneVoteVetoTriggered() { return oneVoteVetoTriggered; }
        public void setOneVoteVetoTriggered(Boolean oneVoteVetoTriggered) { this.oneVoteVetoTriggered = oneVoteVetoTriggered; }


        public String getRiskText() { return riskText; }
        public void setRiskText(String riskText) { this.riskText = riskText; }

    }


    public static class MarketBreadthVO {
        private Integer riseCount;
        private Integer fallCount;
        private Integer flatCount;
        private BigDecimal marketBreadthScore;
        private BigDecimal profitEffectScore;
        private BigDecimal lossEffectScore;

        public Integer getRiseCount() { return riseCount; }
        public void setRiseCount(Integer riseCount) { this.riseCount = riseCount; }


        public Integer getFallCount() { return fallCount; }
        public void setFallCount(Integer fallCount) { this.fallCount = fallCount; }


        public Integer getFlatCount() { return flatCount; }
        public void setFlatCount(Integer flatCount) { this.flatCount = flatCount; }


        public BigDecimal getMarketBreadthScore() { return marketBreadthScore; }
        public void setMarketBreadthScore(BigDecimal marketBreadthScore) { this.marketBreadthScore = marketBreadthScore; }


        public BigDecimal getProfitEffectScore() { return profitEffectScore; }
        public void setProfitEffectScore(BigDecimal profitEffectScore) { this.profitEffectScore = profitEffectScore; }


        public BigDecimal getLossEffectScore() { return lossEffectScore; }
        public void setLossEffectScore(BigDecimal lossEffectScore) { this.lossEffectScore = lossEffectScore; }

    }


    public static class LimitUpDownEcoVO {
        private Integer limitUpCount;
        private Integer limitDownCount;
        private Integer breakBoardCount;
        private BigDecimal breakBoardRate;
        private Integer maxBoardHeight;
        private BigDecimal promotionRate;

        public Integer getLimitUpCount() { return limitUpCount; }
        public void setLimitUpCount(Integer limitUpCount) { this.limitUpCount = limitUpCount; }


        public Integer getLimitDownCount() { return limitDownCount; }
        public void setLimitDownCount(Integer limitDownCount) { this.limitDownCount = limitDownCount; }


        public Integer getBreakBoardCount() { return breakBoardCount; }
        public void setBreakBoardCount(Integer breakBoardCount) { this.breakBoardCount = breakBoardCount; }


        public BigDecimal getBreakBoardRate() { return breakBoardRate; }
        public void setBreakBoardRate(BigDecimal breakBoardRate) { this.breakBoardRate = breakBoardRate; }


        public Integer getMaxBoardHeight() { return maxBoardHeight; }
        public void setMaxBoardHeight(Integer maxBoardHeight) { this.maxBoardHeight = maxBoardHeight; }


        public BigDecimal getPromotionRate() { return promotionRate; }
        public void setPromotionRate(BigDecimal promotionRate) { this.promotionRate = promotionRate; }

    }


    public static class TurnoverSummaryVO {
        private BigDecimal totalTurnoverAmount;
        private BigDecimal turnoverPercentile;
        private String turnoverText;

        public BigDecimal getTotalTurnoverAmount() { return totalTurnoverAmount; }
        public void setTotalTurnoverAmount(BigDecimal totalTurnoverAmount) { this.totalTurnoverAmount = totalTurnoverAmount; }


        public BigDecimal getTurnoverPercentile() { return turnoverPercentile; }
        public void setTurnoverPercentile(BigDecimal turnoverPercentile) { this.turnoverPercentile = turnoverPercentile; }


        public String getTurnoverText() { return turnoverText; }
        public void setTurnoverText(String turnoverText) { this.turnoverText = turnoverText; }

    }


    public static class HistoricalSimilaritySummaryVO {
        private Long topMatchId;
        private LocalDate historicalTradeDate;
        private BigDecimal similarityScore;
        private String matchType;
        private String summaryText;

        public Long getTopMatchId() { return topMatchId; }
        public void setTopMatchId(Long topMatchId) { this.topMatchId = topMatchId; }


        public LocalDate getHistoricalTradeDate() { return historicalTradeDate; }
        public void setHistoricalTradeDate(LocalDate historicalTradeDate) { this.historicalTradeDate = historicalTradeDate; }


        public BigDecimal getSimilarityScore() { return similarityScore; }
        public void setSimilarityScore(BigDecimal similarityScore) { this.similarityScore = similarityScore; }


        public String getMatchType() { return matchType; }
        public void setMatchType(String matchType) { this.matchType = matchType; }


        public String getSummaryText() { return summaryText; }
        public void setSummaryText(String summaryText) { this.summaryText = summaryText; }

    }


    public static class MainlineBriefVO {
        private Long mainlineId;
        private String mainlineName;
        private String lifecycleStage;
        private BigDecimal strengthScore;
        private String leaderStockName;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public String getLifecycleStage() { return lifecycleStage; }
        public void setLifecycleStage(String lifecycleStage) { this.lifecycleStage = lifecycleStage; }


        public BigDecimal getStrengthScore() { return strengthScore; }
        public void setStrengthScore(BigDecimal strengthScore) { this.strengthScore = strengthScore; }


        public String getLeaderStockName() { return leaderStockName; }
        public void setLeaderStockName(String leaderStockName) { this.leaderStockName = leaderStockName; }

    }


    public static class LeaderBriefVO {
        private String stockCode;
        private String stockName;
        private String leaderType;
        private BigDecimal leaderScore;
        private Boolean riskVeto;

        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getStockName() { return stockName; }
        public void setStockName(String stockName) { this.stockName = stockName; }


        public String getLeaderType() { return leaderType; }
        public void setLeaderType(String leaderType) { this.leaderType = leaderType; }


        public BigDecimal getLeaderScore() { return leaderScore; }
        public void setLeaderScore(BigDecimal leaderScore) { this.leaderScore = leaderScore; }


        public Boolean getRiskVeto() { return riskVeto; }
        public void setRiskVeto(Boolean riskVeto) { this.riskVeto = riskVeto; }

    }


    public static class PatternSignalSummaryVO {
        private Integer totalSignalCount;
        private Integer conditionMetCount;
        private Integer riskVetoCount;
        private Integer invalidatedCount;

        public Integer getTotalSignalCount() { return totalSignalCount; }
        public void setTotalSignalCount(Integer totalSignalCount) { this.totalSignalCount = totalSignalCount; }


        public Integer getConditionMetCount() { return conditionMetCount; }
        public void setConditionMetCount(Integer conditionMetCount) { this.conditionMetCount = conditionMetCount; }


        public Integer getRiskVetoCount() { return riskVetoCount; }
        public void setRiskVetoCount(Integer riskVetoCount) { this.riskVetoCount = riskVetoCount; }


        public Integer getInvalidatedCount() { return invalidatedCount; }
        public void setInvalidatedCount(Integer invalidatedCount) { this.invalidatedCount = invalidatedCount; }

    }


    public static class RiskVetoSummaryVO {
        private Integer vetoCount;
        private String majorVetoReason;
        private String vetoText;

        public Integer getVetoCount() { return vetoCount; }
        public void setVetoCount(Integer vetoCount) { this.vetoCount = vetoCount; }


        public String getMajorVetoReason() { return majorVetoReason; }
        public void setMajorVetoReason(String majorVetoReason) { this.majorVetoReason = majorVetoReason; }


        public String getVetoText() { return vetoText; }
        public void setVetoText(String vetoText) { this.vetoText = vetoText; }

    }

}
