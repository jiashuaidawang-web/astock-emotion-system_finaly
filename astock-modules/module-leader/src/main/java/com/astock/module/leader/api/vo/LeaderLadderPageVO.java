package com.astock.module.leader.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class LeaderLadderPageVO {
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private LeaderLadderOverviewVO overview;
    private List<LeaderCardVO> marketLeaders;
    private List<LeaderCardVO> mainlineLeaders;
    private List<LeaderCardVO> sectorLeaders;
    private List<LeaderCardVO> highBoardLeaders;
    private List<LeaderCardVO> trendLeaders;
    private List<LeaderCardVO> compensationLeaders;
    private List<LeaderCardVO> switchLeaders;
    private List<LeaderCardVO> followers;
    private List<ConsecutiveBoardLadderVO> consecutiveBoardLadders;
    private List<MainlineLeaderLadderVO> mainlineLadders;
    private List<TrendLeaderLadderVO> trendLadders;
    private List<LeaderDriveRankVO> driveRanks;
    private List<LeaderNegativeFeedbackVO> negativeFeedbacks;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public LeaderLadderOverviewVO getOverview() { return overview; }
    public void setOverview(LeaderLadderOverviewVO overview) { this.overview = overview; }


    public List<LeaderCardVO> getMarketLeaders() { return marketLeaders; }
    public void setMarketLeaders(List<LeaderCardVO> marketLeaders) { this.marketLeaders = marketLeaders; }


    public List<LeaderCardVO> getMainlineLeaders() { return mainlineLeaders; }
    public void setMainlineLeaders(List<LeaderCardVO> mainlineLeaders) { this.mainlineLeaders = mainlineLeaders; }


    public List<LeaderCardVO> getSectorLeaders() { return sectorLeaders; }
    public void setSectorLeaders(List<LeaderCardVO> sectorLeaders) { this.sectorLeaders = sectorLeaders; }


    public List<LeaderCardVO> getHighBoardLeaders() { return highBoardLeaders; }
    public void setHighBoardLeaders(List<LeaderCardVO> highBoardLeaders) { this.highBoardLeaders = highBoardLeaders; }


    public List<LeaderCardVO> getTrendLeaders() { return trendLeaders; }
    public void setTrendLeaders(List<LeaderCardVO> trendLeaders) { this.trendLeaders = trendLeaders; }


    public List<LeaderCardVO> getCompensationLeaders() { return compensationLeaders; }
    public void setCompensationLeaders(List<LeaderCardVO> compensationLeaders) { this.compensationLeaders = compensationLeaders; }


    public List<LeaderCardVO> getSwitchLeaders() { return switchLeaders; }
    public void setSwitchLeaders(List<LeaderCardVO> switchLeaders) { this.switchLeaders = switchLeaders; }


    public List<LeaderCardVO> getFollowers() { return followers; }
    public void setFollowers(List<LeaderCardVO> followers) { this.followers = followers; }


    public List<ConsecutiveBoardLadderVO> getConsecutiveBoardLadders() { return consecutiveBoardLadders; }
    public void setConsecutiveBoardLadders(List<ConsecutiveBoardLadderVO> consecutiveBoardLadders) { this.consecutiveBoardLadders = consecutiveBoardLadders; }


    public List<MainlineLeaderLadderVO> getMainlineLadders() { return mainlineLadders; }
    public void setMainlineLadders(List<MainlineLeaderLadderVO> mainlineLadders) { this.mainlineLadders = mainlineLadders; }


    public List<TrendLeaderLadderVO> getTrendLadders() { return trendLadders; }
    public void setTrendLadders(List<TrendLeaderLadderVO> trendLadders) { this.trendLadders = trendLadders; }


    public List<LeaderDriveRankVO> getDriveRanks() { return driveRanks; }
    public void setDriveRanks(List<LeaderDriveRankVO> driveRanks) { this.driveRanks = driveRanks; }


    public List<LeaderNegativeFeedbackVO> getNegativeFeedbacks() { return negativeFeedbacks; }
    public void setNegativeFeedbacks(List<LeaderNegativeFeedbackVO> negativeFeedbacks) { this.negativeFeedbacks = negativeFeedbacks; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class LeaderLadderOverviewVO {
        private Boolean hasMarketLeader;
        private String marketLeaderStockCode;
        private String marketLeaderStockName;
        private BigDecimal marketLeaderScore;
        private Integer mainlineLeaderCount;
        private Integer highBoardLeaderCount;
        private Integer trendLeaderCount;
        private Integer followerCount;
        private Integer maxBoardHeight;
        private BigDecimal overallDriveScore;
        private BigDecimal overallNegativeFeedbackScore;
        private String overviewText;

        public Boolean getHasMarketLeader() { return hasMarketLeader; }
        public void setHasMarketLeader(Boolean hasMarketLeader) { this.hasMarketLeader = hasMarketLeader; }


        public String getMarketLeaderStockCode() { return marketLeaderStockCode; }
        public void setMarketLeaderStockCode(String marketLeaderStockCode) { this.marketLeaderStockCode = marketLeaderStockCode; }


        public String getMarketLeaderStockName() { return marketLeaderStockName; }
        public void setMarketLeaderStockName(String marketLeaderStockName) { this.marketLeaderStockName = marketLeaderStockName; }


        public BigDecimal getMarketLeaderScore() { return marketLeaderScore; }
        public void setMarketLeaderScore(BigDecimal marketLeaderScore) { this.marketLeaderScore = marketLeaderScore; }


        public Integer getMainlineLeaderCount() { return mainlineLeaderCount; }
        public void setMainlineLeaderCount(Integer mainlineLeaderCount) { this.mainlineLeaderCount = mainlineLeaderCount; }


        public Integer getHighBoardLeaderCount() { return highBoardLeaderCount; }
        public void setHighBoardLeaderCount(Integer highBoardLeaderCount) { this.highBoardLeaderCount = highBoardLeaderCount; }


        public Integer getTrendLeaderCount() { return trendLeaderCount; }
        public void setTrendLeaderCount(Integer trendLeaderCount) { this.trendLeaderCount = trendLeaderCount; }


        public Integer getFollowerCount() { return followerCount; }
        public void setFollowerCount(Integer followerCount) { this.followerCount = followerCount; }


        public Integer getMaxBoardHeight() { return maxBoardHeight; }
        public void setMaxBoardHeight(Integer maxBoardHeight) { this.maxBoardHeight = maxBoardHeight; }


        public BigDecimal getOverallDriveScore() { return overallDriveScore; }
        public void setOverallDriveScore(BigDecimal overallDriveScore) { this.overallDriveScore = overallDriveScore; }


        public BigDecimal getOverallNegativeFeedbackScore() { return overallNegativeFeedbackScore; }
        public void setOverallNegativeFeedbackScore(BigDecimal overallNegativeFeedbackScore) { this.overallNegativeFeedbackScore = overallNegativeFeedbackScore; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class LeaderCardVO {
        private String stockCode;
        private String stockName;
        private String leaderType;
        private String leaderStatus;
        private Long mainlineId;
        private String mainlineName;
        private String sectorName;
        private BigDecimal leaderScore;
        private Integer rankNo;
        private BigDecimal driveScore;
        private BigDecimal negativeFeedbackScore;
        private Integer consecutiveBoardHeight;
        private Boolean limitUp;
        private Boolean brokenBoard;
        private Boolean inPatternWatchPool;
        private Boolean riskVeto;
        private String leaderSummary;
        private String riskSummary;

        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getStockName() { return stockName; }
        public void setStockName(String stockName) { this.stockName = stockName; }


        public String getLeaderType() { return leaderType; }
        public void setLeaderType(String leaderType) { this.leaderType = leaderType; }


        public String getLeaderStatus() { return leaderStatus; }
        public void setLeaderStatus(String leaderStatus) { this.leaderStatus = leaderStatus; }


        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public String getSectorName() { return sectorName; }
        public void setSectorName(String sectorName) { this.sectorName = sectorName; }


        public BigDecimal getLeaderScore() { return leaderScore; }
        public void setLeaderScore(BigDecimal leaderScore) { this.leaderScore = leaderScore; }


        public Integer getRankNo() { return rankNo; }
        public void setRankNo(Integer rankNo) { this.rankNo = rankNo; }


        public BigDecimal getDriveScore() { return driveScore; }
        public void setDriveScore(BigDecimal driveScore) { this.driveScore = driveScore; }


        public BigDecimal getNegativeFeedbackScore() { return negativeFeedbackScore; }
        public void setNegativeFeedbackScore(BigDecimal negativeFeedbackScore) { this.negativeFeedbackScore = negativeFeedbackScore; }


        public Integer getConsecutiveBoardHeight() { return consecutiveBoardHeight; }
        public void setConsecutiveBoardHeight(Integer consecutiveBoardHeight) { this.consecutiveBoardHeight = consecutiveBoardHeight; }


        public Boolean getLimitUp() { return limitUp; }
        public void setLimitUp(Boolean limitUp) { this.limitUp = limitUp; }


        public Boolean getBrokenBoard() { return brokenBoard; }
        public void setBrokenBoard(Boolean brokenBoard) { this.brokenBoard = brokenBoard; }


        public Boolean getInPatternWatchPool() { return inPatternWatchPool; }
        public void setInPatternWatchPool(Boolean inPatternWatchPool) { this.inPatternWatchPool = inPatternWatchPool; }


        public Boolean getRiskVeto() { return riskVeto; }
        public void setRiskVeto(Boolean riskVeto) { this.riskVeto = riskVeto; }


        public String getLeaderSummary() { return leaderSummary; }
        public void setLeaderSummary(String leaderSummary) { this.leaderSummary = leaderSummary; }


        public String getRiskSummary() { return riskSummary; }
        public void setRiskSummary(String riskSummary) { this.riskSummary = riskSummary; }

    }


    public static class ConsecutiveBoardLadderVO {
        private Integer boardHeight;
        private Integer stockCount;
        private List<LeaderCardVO> stocks;
        private String ladderText;

        public Integer getBoardHeight() { return boardHeight; }
        public void setBoardHeight(Integer boardHeight) { this.boardHeight = boardHeight; }


        public Integer getStockCount() { return stockCount; }
        public void setStockCount(Integer stockCount) { this.stockCount = stockCount; }


        public List<LeaderCardVO> getStocks() { return stocks; }
        public void setStocks(List<LeaderCardVO> stocks) { this.stocks = stocks; }


        public String getLadderText() { return ladderText; }
        public void setLadderText(String ladderText) { this.ladderText = ladderText; }

    }


    public static class MainlineLeaderLadderVO {
        private Long mainlineId;
        private String mainlineName;
        private List<LeaderCardVO> leaders;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public List<LeaderCardVO> getLeaders() { return leaders; }
        public void setLeaders(List<LeaderCardVO> leaders) { this.leaders = leaders; }

    }


    public static class TrendLeaderLadderVO {
        private String trendType;
        private List<LeaderCardVO> leaders;

        public String getTrendType() { return trendType; }
        public void setTrendType(String trendType) { this.trendType = trendType; }


        public List<LeaderCardVO> getLeaders() { return leaders; }
        public void setLeaders(List<LeaderCardVO> leaders) { this.leaders = leaders; }

    }


    public static class LeaderDriveRankVO {
        private String stockCode;
        private String stockName;
        private BigDecimal driveScore;
        private String driveText;

        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getStockName() { return stockName; }
        public void setStockName(String stockName) { this.stockName = stockName; }


        public BigDecimal getDriveScore() { return driveScore; }
        public void setDriveScore(BigDecimal driveScore) { this.driveScore = driveScore; }


        public String getDriveText() { return driveText; }
        public void setDriveText(String driveText) { this.driveText = driveText; }

    }


    public static class LeaderNegativeFeedbackVO {
        private String stockCode;
        private String stockName;
        private BigDecimal negativeFeedbackScore;
        private Boolean triggerRiskControl;
        private String feedbackText;

        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getStockName() { return stockName; }
        public void setStockName(String stockName) { this.stockName = stockName; }


        public BigDecimal getNegativeFeedbackScore() { return negativeFeedbackScore; }
        public void setNegativeFeedbackScore(BigDecimal negativeFeedbackScore) { this.negativeFeedbackScore = negativeFeedbackScore; }


        public Boolean getTriggerRiskControl() { return triggerRiskControl; }
        public void setTriggerRiskControl(Boolean triggerRiskControl) { this.triggerRiskControl = triggerRiskControl; }


        public String getFeedbackText() { return feedbackText; }
        public void setFeedbackText(String feedbackText) { this.feedbackText = feedbackText; }

    }

}
