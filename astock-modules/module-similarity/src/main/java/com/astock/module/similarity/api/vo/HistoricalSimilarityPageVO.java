package com.astock.module.similarity.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class HistoricalSimilarityPageVO {
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private CurrentMarketProfileVO currentProfile;
    private SimilarityOverviewVO overview;
    private List<SimilarityMatchVO> singleDayMatches;
    private List<SimilarityMatchVO> threeDayMatches;
    private List<SimilarityMatchVO> fiveDayMatches;
    private List<SimilarityMatchVO> tenDayMatches;
    private SimilarityScoreBreakdownVO scoreBreakdown;
    private List<SimilarityFactorVO> similarFactors;
    private List<SimilarityFactorVO> differentFactors;
    private FollowingPerformanceVO followingPerformance;
    private List<SimilarityPathPointVO> pathComparison;
    private String conclusion;
    private List<String> riskTips;
    private BacktestEntryVO backtestEntry;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public CurrentMarketProfileVO getCurrentProfile() { return currentProfile; }
    public void setCurrentProfile(CurrentMarketProfileVO currentProfile) { this.currentProfile = currentProfile; }


    public SimilarityOverviewVO getOverview() { return overview; }
    public void setOverview(SimilarityOverviewVO overview) { this.overview = overview; }


    public List<SimilarityMatchVO> getSingleDayMatches() { return singleDayMatches; }
    public void setSingleDayMatches(List<SimilarityMatchVO> singleDayMatches) { this.singleDayMatches = singleDayMatches; }


    public List<SimilarityMatchVO> getThreeDayMatches() { return threeDayMatches; }
    public void setThreeDayMatches(List<SimilarityMatchVO> threeDayMatches) { this.threeDayMatches = threeDayMatches; }


    public List<SimilarityMatchVO> getFiveDayMatches() { return fiveDayMatches; }
    public void setFiveDayMatches(List<SimilarityMatchVO> fiveDayMatches) { this.fiveDayMatches = fiveDayMatches; }


    public List<SimilarityMatchVO> getTenDayMatches() { return tenDayMatches; }
    public void setTenDayMatches(List<SimilarityMatchVO> tenDayMatches) { this.tenDayMatches = tenDayMatches; }


    public SimilarityScoreBreakdownVO getScoreBreakdown() { return scoreBreakdown; }
    public void setScoreBreakdown(SimilarityScoreBreakdownVO scoreBreakdown) { this.scoreBreakdown = scoreBreakdown; }


    public List<SimilarityFactorVO> getSimilarFactors() { return similarFactors; }
    public void setSimilarFactors(List<SimilarityFactorVO> similarFactors) { this.similarFactors = similarFactors; }


    public List<SimilarityFactorVO> getDifferentFactors() { return differentFactors; }
    public void setDifferentFactors(List<SimilarityFactorVO> differentFactors) { this.differentFactors = differentFactors; }


    public FollowingPerformanceVO getFollowingPerformance() { return followingPerformance; }
    public void setFollowingPerformance(FollowingPerformanceVO followingPerformance) { this.followingPerformance = followingPerformance; }


    public List<SimilarityPathPointVO> getPathComparison() { return pathComparison; }
    public void setPathComparison(List<SimilarityPathPointVO> pathComparison) { this.pathComparison = pathComparison; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }


    public BacktestEntryVO getBacktestEntry() { return backtestEntry; }
    public void setBacktestEntry(BacktestEntryVO backtestEntry) { this.backtestEntry = backtestEntry; }



    public static class CurrentMarketProfileVO {
        private String emotionStage;
        private BigDecimal riskScore;
        private Integer limitUpCount;
        private Integer limitDownCount;
        private BigDecimal turnoverAmount;
        private String strongestMainline;

        public String getEmotionStage() { return emotionStage; }
        public void setEmotionStage(String emotionStage) { this.emotionStage = emotionStage; }


        public BigDecimal getRiskScore() { return riskScore; }
        public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }


        public Integer getLimitUpCount() { return limitUpCount; }
        public void setLimitUpCount(Integer limitUpCount) { this.limitUpCount = limitUpCount; }


        public Integer getLimitDownCount() { return limitDownCount; }
        public void setLimitDownCount(Integer limitDownCount) { this.limitDownCount = limitDownCount; }


        public BigDecimal getTurnoverAmount() { return turnoverAmount; }
        public void setTurnoverAmount(BigDecimal turnoverAmount) { this.turnoverAmount = turnoverAmount; }


        public String getStrongestMainline() { return strongestMainline; }
        public void setStrongestMainline(String strongestMainline) { this.strongestMainline = strongestMainline; }

    }


    public static class SimilarityOverviewVO {
        private Integer matchCount;
        private BigDecimal topSimilarityScore;
        private String topMatchType;
        private LocalDate topHistoricalDate;
        private String overviewText;

        public Integer getMatchCount() { return matchCount; }
        public void setMatchCount(Integer matchCount) { this.matchCount = matchCount; }


        public BigDecimal getTopSimilarityScore() { return topSimilarityScore; }
        public void setTopSimilarityScore(BigDecimal topSimilarityScore) { this.topSimilarityScore = topSimilarityScore; }


        public String getTopMatchType() { return topMatchType; }
        public void setTopMatchType(String topMatchType) { this.topMatchType = topMatchType; }


        public LocalDate getTopHistoricalDate() { return topHistoricalDate; }
        public void setTopHistoricalDate(LocalDate topHistoricalDate) { this.topHistoricalDate = topHistoricalDate; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class SimilarityMatchVO {
        private Long matchId;
        private String matchType;
        private Long sampleId;
        private LocalDate historicalTradeDate;
        private String historicalStage;
        private BigDecimal totalSimilarityScore;
        private BigDecimal future1dReturn;
        private BigDecimal future3dReturn;
        private BigDecimal future5dReturn;
        private BigDecimal maxDrawdown;
        private String referenceText;
        private String riskText;

        public Long getMatchId() { return matchId; }
        public void setMatchId(Long matchId) { this.matchId = matchId; }


        public String getMatchType() { return matchType; }
        public void setMatchType(String matchType) { this.matchType = matchType; }


        public Long getSampleId() { return sampleId; }
        public void setSampleId(Long sampleId) { this.sampleId = sampleId; }


        public LocalDate getHistoricalTradeDate() { return historicalTradeDate; }
        public void setHistoricalTradeDate(LocalDate historicalTradeDate) { this.historicalTradeDate = historicalTradeDate; }


        public String getHistoricalStage() { return historicalStage; }
        public void setHistoricalStage(String historicalStage) { this.historicalStage = historicalStage; }


        public BigDecimal getTotalSimilarityScore() { return totalSimilarityScore; }
        public void setTotalSimilarityScore(BigDecimal totalSimilarityScore) { this.totalSimilarityScore = totalSimilarityScore; }


        public BigDecimal getFuture1dReturn() { return future1dReturn; }
        public void setFuture1dReturn(BigDecimal future1dReturn) { this.future1dReturn = future1dReturn; }


        public BigDecimal getFuture3dReturn() { return future3dReturn; }
        public void setFuture3dReturn(BigDecimal future3dReturn) { this.future3dReturn = future3dReturn; }


        public BigDecimal getFuture5dReturn() { return future5dReturn; }
        public void setFuture5dReturn(BigDecimal future5dReturn) { this.future5dReturn = future5dReturn; }


        public BigDecimal getMaxDrawdown() { return maxDrawdown; }
        public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }


        public String getReferenceText() { return referenceText; }
        public void setReferenceText(String referenceText) { this.referenceText = referenceText; }


        public String getRiskText() { return riskText; }
        public void setRiskText(String riskText) { this.riskText = riskText; }

    }


    public static class SimilarityScoreBreakdownVO {
        private BigDecimal marketEnvSimilarityScore;
        private BigDecimal emotionCycleSimilarityScore;
        private BigDecimal themeLeaderSimilarityScore;
        private List<SimilarityDimensionScoreVO> dimensions;

        public BigDecimal getMarketEnvSimilarityScore() { return marketEnvSimilarityScore; }
        public void setMarketEnvSimilarityScore(BigDecimal marketEnvSimilarityScore) { this.marketEnvSimilarityScore = marketEnvSimilarityScore; }


        public BigDecimal getEmotionCycleSimilarityScore() { return emotionCycleSimilarityScore; }
        public void setEmotionCycleSimilarityScore(BigDecimal emotionCycleSimilarityScore) { this.emotionCycleSimilarityScore = emotionCycleSimilarityScore; }


        public BigDecimal getThemeLeaderSimilarityScore() { return themeLeaderSimilarityScore; }
        public void setThemeLeaderSimilarityScore(BigDecimal themeLeaderSimilarityScore) { this.themeLeaderSimilarityScore = themeLeaderSimilarityScore; }


        public List<SimilarityDimensionScoreVO> getDimensions() { return dimensions; }
        public void setDimensions(List<SimilarityDimensionScoreVO> dimensions) { this.dimensions = dimensions; }

    }


    public static class SimilarityDimensionScoreVO {
        private String dimensionCode;
        private String dimensionName;
        private BigDecimal score;
        private BigDecimal weight;

        public String getDimensionCode() { return dimensionCode; }
        public void setDimensionCode(String dimensionCode) { this.dimensionCode = dimensionCode; }


        public String getDimensionName() { return dimensionName; }
        public void setDimensionName(String dimensionName) { this.dimensionName = dimensionName; }


        public BigDecimal getScore() { return score; }
        public void setScore(BigDecimal score) { this.score = score; }


        public BigDecimal getWeight() { return weight; }
        public void setWeight(BigDecimal weight) { this.weight = weight; }

    }


    public static class SimilarityFactorVO {
        private String factorCode;
        private String factorName;
        private String currentValue;
        private String historicalValue;
        private BigDecimal similarityScore;
        private String explanation;

        public String getFactorCode() { return factorCode; }
        public void setFactorCode(String factorCode) { this.factorCode = factorCode; }


        public String getFactorName() { return factorName; }
        public void setFactorName(String factorName) { this.factorName = factorName; }


        public String getCurrentValue() { return currentValue; }
        public void setCurrentValue(String currentValue) { this.currentValue = currentValue; }


        public String getHistoricalValue() { return historicalValue; }
        public void setHistoricalValue(String historicalValue) { this.historicalValue = historicalValue; }


        public BigDecimal getSimilarityScore() { return similarityScore; }
        public void setSimilarityScore(BigDecimal similarityScore) { this.similarityScore = similarityScore; }


        public String getExplanation() { return explanation; }
        public void setExplanation(String explanation) { this.explanation = explanation; }

    }


    public static class FollowingPerformanceVO {
        private BigDecimal future1dReturn;
        private BigDecimal future3dReturn;
        private BigDecimal future5dReturn;
        private BigDecimal future10dReturn;
        private BigDecimal maxDrawdown;
        private String followingPathText;

        public BigDecimal getFuture1dReturn() { return future1dReturn; }
        public void setFuture1dReturn(BigDecimal future1dReturn) { this.future1dReturn = future1dReturn; }


        public BigDecimal getFuture3dReturn() { return future3dReturn; }
        public void setFuture3dReturn(BigDecimal future3dReturn) { this.future3dReturn = future3dReturn; }


        public BigDecimal getFuture5dReturn() { return future5dReturn; }
        public void setFuture5dReturn(BigDecimal future5dReturn) { this.future5dReturn = future5dReturn; }


        public BigDecimal getFuture10dReturn() { return future10dReturn; }
        public void setFuture10dReturn(BigDecimal future10dReturn) { this.future10dReturn = future10dReturn; }


        public BigDecimal getMaxDrawdown() { return maxDrawdown; }
        public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }


        public String getFollowingPathText() { return followingPathText; }
        public void setFollowingPathText(String followingPathText) { this.followingPathText = followingPathText; }

    }


    public static class SimilarityPathPointVO {
        private LocalDate tradeDate;
        private String currentStage;
        private String historicalStage;
        private BigDecimal similarityScore;

        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


        public String getCurrentStage() { return currentStage; }
        public void setCurrentStage(String currentStage) { this.currentStage = currentStage; }


        public String getHistoricalStage() { return historicalStage; }
        public void setHistoricalStage(String historicalStage) { this.historicalStage = historicalStage; }


        public BigDecimal getSimilarityScore() { return similarityScore; }
        public void setSimilarityScore(BigDecimal similarityScore) { this.similarityScore = similarityScore; }

    }


    public static class BacktestEntryVO {
        private Boolean available;
        private Long taskId;
        private Long reportId;
        private String targetUrl;

        public Boolean getAvailable() { return available; }
        public void setAvailable(Boolean available) { this.available = available; }


        public Long getTaskId() { return taskId; }
        public void setTaskId(Long taskId) { this.taskId = taskId; }


        public Long getReportId() { return reportId; }
        public void setReportId(Long reportId) { this.reportId = reportId; }


        public String getTargetUrl() { return targetUrl; }
        public void setTargetUrl(String targetUrl) { this.targetUrl = targetUrl; }

    }

}
