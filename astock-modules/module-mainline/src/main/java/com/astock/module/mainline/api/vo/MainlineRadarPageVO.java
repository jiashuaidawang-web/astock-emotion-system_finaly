package com.astock.module.mainline.api.vo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class MainlineRadarPageVO {
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private MainlineOverviewVO overview;
    private List<MainlineRankVO> mainlineRanks;
    private List<MainlineLifecycleVO> lifecycleList;
    private MainlineCompetitionVO competition;
    private List<MainlineSwitchVO> switchSignals;
    private List<MainlineScoreBreakdownVO> scoreBreakdowns;
    private List<MainlineLadderVO> ladders;
    private List<MainlineLeaderVO> leaders;
    private List<MainlineRiskVO> risks;
    private List<HistoricalMainlineSampleVO> historicalSamples;
    private String conclusion;
    private List<String> riskTips;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }


    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }


    public MainlineOverviewVO getOverview() { return overview; }
    public void setOverview(MainlineOverviewVO overview) { this.overview = overview; }


    public List<MainlineRankVO> getMainlineRanks() { return mainlineRanks; }
    public void setMainlineRanks(List<MainlineRankVO> mainlineRanks) { this.mainlineRanks = mainlineRanks; }


    public List<MainlineLifecycleVO> getLifecycleList() { return lifecycleList; }
    public void setLifecycleList(List<MainlineLifecycleVO> lifecycleList) { this.lifecycleList = lifecycleList; }


    public MainlineCompetitionVO getCompetition() { return competition; }
    public void setCompetition(MainlineCompetitionVO competition) { this.competition = competition; }


    public List<MainlineSwitchVO> getSwitchSignals() { return switchSignals; }
    public void setSwitchSignals(List<MainlineSwitchVO> switchSignals) { this.switchSignals = switchSignals; }


    public List<MainlineScoreBreakdownVO> getScoreBreakdowns() { return scoreBreakdowns; }
    public void setScoreBreakdowns(List<MainlineScoreBreakdownVO> scoreBreakdowns) { this.scoreBreakdowns = scoreBreakdowns; }


    public List<MainlineLadderVO> getLadders() { return ladders; }
    public void setLadders(List<MainlineLadderVO> ladders) { this.ladders = ladders; }


    public List<MainlineLeaderVO> getLeaders() { return leaders; }
    public void setLeaders(List<MainlineLeaderVO> leaders) { this.leaders = leaders; }


    public List<MainlineRiskVO> getRisks() { return risks; }
    public void setRisks(List<MainlineRiskVO> risks) { this.risks = risks; }


    public List<HistoricalMainlineSampleVO> getHistoricalSamples() { return historicalSamples; }
    public void setHistoricalSamples(List<HistoricalMainlineSampleVO> historicalSamples) { this.historicalSamples = historicalSamples; }


    public String getConclusion() { return conclusion; }
    public void setConclusion(String conclusion) { this.conclusion = conclusion; }


    public List<String> getRiskTips() { return riskTips; }
    public void setRiskTips(List<String> riskTips) { this.riskTips = riskTips; }



    public static class MainlineOverviewVO {
        private Integer mainlineCount;
        private Integer confirmedCount;
        private Integer candidateCount;
        private String strongestMainlineName;
        private BigDecimal strongestScore;
        private String overviewText;

        public Integer getMainlineCount() { return mainlineCount; }
        public void setMainlineCount(Integer mainlineCount) { this.mainlineCount = mainlineCount; }


        public Integer getConfirmedCount() { return confirmedCount; }
        public void setConfirmedCount(Integer confirmedCount) { this.confirmedCount = confirmedCount; }


        public Integer getCandidateCount() { return candidateCount; }
        public void setCandidateCount(Integer candidateCount) { this.candidateCount = candidateCount; }


        public String getStrongestMainlineName() { return strongestMainlineName; }
        public void setStrongestMainlineName(String strongestMainlineName) { this.strongestMainlineName = strongestMainlineName; }


        public BigDecimal getStrongestScore() { return strongestScore; }
        public void setStrongestScore(BigDecimal strongestScore) { this.strongestScore = strongestScore; }


        public String getOverviewText() { return overviewText; }
        public void setOverviewText(String overviewText) { this.overviewText = overviewText; }

    }


    public static class MainlineRankVO {
        private Long mainlineId;
        private String mainlineName;
        private String mainlineStatus;
        private String lifecycleStage;
        private String themeRole;
        private BigDecimal mainlineStrengthScore;
        private Integer rankNo;
        private String leaderStockName;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public String getMainlineStatus() { return mainlineStatus; }
        public void setMainlineStatus(String mainlineStatus) { this.mainlineStatus = mainlineStatus; }


        public String getLifecycleStage() { return lifecycleStage; }
        public void setLifecycleStage(String lifecycleStage) { this.lifecycleStage = lifecycleStage; }


        public String getThemeRole() { return themeRole; }
        public void setThemeRole(String themeRole) { this.themeRole = themeRole; }


        public BigDecimal getMainlineStrengthScore() { return mainlineStrengthScore; }
        public void setMainlineStrengthScore(BigDecimal mainlineStrengthScore) { this.mainlineStrengthScore = mainlineStrengthScore; }


        public Integer getRankNo() { return rankNo; }
        public void setRankNo(Integer rankNo) { this.rankNo = rankNo; }


        public String getLeaderStockName() { return leaderStockName; }
        public void setLeaderStockName(String leaderStockName) { this.leaderStockName = leaderStockName; }

    }


    public static class MainlineLifecycleVO {
        private Long mainlineId;
        private String mainlineName;
        private String lifecycleStage;
        private String lifecycleText;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public String getLifecycleStage() { return lifecycleStage; }
        public void setLifecycleStage(String lifecycleStage) { this.lifecycleStage = lifecycleStage; }


        public String getLifecycleText() { return lifecycleText; }
        public void setLifecycleText(String lifecycleText) { this.lifecycleText = lifecycleText; }

    }


    public static class MainlineCompetitionVO {
        private String competitionStatus;
        private List<MainlineCompetitionItemVO> items;
        private String competitionText;

        public String getCompetitionStatus() { return competitionStatus; }
        public void setCompetitionStatus(String competitionStatus) { this.competitionStatus = competitionStatus; }


        public List<MainlineCompetitionItemVO> getItems() { return items; }
        public void setItems(List<MainlineCompetitionItemVO> items) { this.items = items; }


        public String getCompetitionText() { return competitionText; }
        public void setCompetitionText(String competitionText) { this.competitionText = competitionText; }

    }


    public static class MainlineCompetitionItemVO {
        private Long mainlineId;
        private String mainlineName;
        private BigDecimal strengthScore;
        private String role;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public BigDecimal getStrengthScore() { return strengthScore; }
        public void setStrengthScore(BigDecimal strengthScore) { this.strengthScore = strengthScore; }


        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }

    }


    public static class MainlineSwitchVO {
        private Long oldMainlineId;
        private String oldMainlineName;
        private Long newMainlineId;
        private String newMainlineName;
        private String switchStatus;
        private BigDecimal switchScore;
        private String riskText;

        public Long getOldMainlineId() { return oldMainlineId; }
        public void setOldMainlineId(Long oldMainlineId) { this.oldMainlineId = oldMainlineId; }


        public String getOldMainlineName() { return oldMainlineName; }
        public void setOldMainlineName(String oldMainlineName) { this.oldMainlineName = oldMainlineName; }


        public Long getNewMainlineId() { return newMainlineId; }
        public void setNewMainlineId(Long newMainlineId) { this.newMainlineId = newMainlineId; }


        public String getNewMainlineName() { return newMainlineName; }
        public void setNewMainlineName(String newMainlineName) { this.newMainlineName = newMainlineName; }


        public String getSwitchStatus() { return switchStatus; }
        public void setSwitchStatus(String switchStatus) { this.switchStatus = switchStatus; }


        public BigDecimal getSwitchScore() { return switchScore; }
        public void setSwitchScore(BigDecimal switchScore) { this.switchScore = switchScore; }


        public String getRiskText() { return riskText; }
        public void setRiskText(String riskText) { this.riskText = riskText; }

    }


    public static class MainlineScoreBreakdownVO {
        private Long mainlineId;
        private BigDecimal limitUpClusterScore;
        private BigDecimal turnoverConcentrationScore;
        private BigDecimal continuityScore;
        private BigDecimal ladderIntegrityScore;
        private BigDecimal leaderDriveScore;
        private BigDecimal emotionMatchScore;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public BigDecimal getLimitUpClusterScore() { return limitUpClusterScore; }
        public void setLimitUpClusterScore(BigDecimal limitUpClusterScore) { this.limitUpClusterScore = limitUpClusterScore; }


        public BigDecimal getTurnoverConcentrationScore() { return turnoverConcentrationScore; }
        public void setTurnoverConcentrationScore(BigDecimal turnoverConcentrationScore) { this.turnoverConcentrationScore = turnoverConcentrationScore; }


        public BigDecimal getContinuityScore() { return continuityScore; }
        public void setContinuityScore(BigDecimal continuityScore) { this.continuityScore = continuityScore; }


        public BigDecimal getLadderIntegrityScore() { return ladderIntegrityScore; }
        public void setLadderIntegrityScore(BigDecimal ladderIntegrityScore) { this.ladderIntegrityScore = ladderIntegrityScore; }


        public BigDecimal getLeaderDriveScore() { return leaderDriveScore; }
        public void setLeaderDriveScore(BigDecimal leaderDriveScore) { this.leaderDriveScore = leaderDriveScore; }


        public BigDecimal getEmotionMatchScore() { return emotionMatchScore; }
        public void setEmotionMatchScore(BigDecimal emotionMatchScore) { this.emotionMatchScore = emotionMatchScore; }

    }


    public static class MainlineLadderVO {
        private Long mainlineId;
        private String mainlineName;
        private Integer maxBoardHeight;
        private Integer limitUpCount;
        private String ladderText;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public Integer getMaxBoardHeight() { return maxBoardHeight; }
        public void setMaxBoardHeight(Integer maxBoardHeight) { this.maxBoardHeight = maxBoardHeight; }


        public Integer getLimitUpCount() { return limitUpCount; }
        public void setLimitUpCount(Integer limitUpCount) { this.limitUpCount = limitUpCount; }


        public String getLadderText() { return ladderText; }
        public void setLadderText(String ladderText) { this.ladderText = ladderText; }

    }


    public static class MainlineLeaderVO {
        private Long mainlineId;
        private String stockCode;
        private String stockName;
        private String leaderType;
        private BigDecimal leaderScore;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getStockCode() { return stockCode; }
        public void setStockCode(String stockCode) { this.stockCode = stockCode; }


        public String getStockName() { return stockName; }
        public void setStockName(String stockName) { this.stockName = stockName; }


        public String getLeaderType() { return leaderType; }
        public void setLeaderType(String leaderType) { this.leaderType = leaderType; }


        public BigDecimal getLeaderScore() { return leaderScore; }
        public void setLeaderScore(BigDecimal leaderScore) { this.leaderScore = leaderScore; }

    }


    public static class MainlineRiskVO {
        private Long mainlineId;
        private String riskType;
        private String riskLevel;
        private BigDecimal riskScore;
        private String riskText;

        public Long getMainlineId() { return mainlineId; }
        public void setMainlineId(Long mainlineId) { this.mainlineId = mainlineId; }


        public String getRiskType() { return riskType; }
        public void setRiskType(String riskType) { this.riskType = riskType; }


        public String getRiskLevel() { return riskLevel; }
        public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


        public BigDecimal getRiskScore() { return riskScore; }
        public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }


        public String getRiskText() { return riskText; }
        public void setRiskText(String riskText) { this.riskText = riskText; }

    }


    public static class HistoricalMainlineSampleVO {
        private Long sampleId;
        private LocalDate tradeDate;
        private String mainlineName;
        private BigDecimal similarityScore;
        private String sampleText;

        public Long getSampleId() { return sampleId; }
        public void setSampleId(Long sampleId) { this.sampleId = sampleId; }


        public LocalDate getTradeDate() { return tradeDate; }
        public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }


        public String getMainlineName() { return mainlineName; }
        public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }


        public BigDecimal getSimilarityScore() { return similarityScore; }
        public void setSimilarityScore(BigDecimal similarityScore) { this.similarityScore = similarityScore; }


        public String getSampleText() { return sampleText; }
        public void setSampleText(String sampleText) { this.sampleText = sampleText; }

    }

}
