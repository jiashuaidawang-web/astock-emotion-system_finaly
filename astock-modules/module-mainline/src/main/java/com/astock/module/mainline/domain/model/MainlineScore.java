package com.astock.module.mainline.domain.model;

import java.math.BigDecimal;

public class MainlineScore {
    private MainlineThemeFeature feature;
    private BigDecimal limitUpClusterScore;
    private BigDecimal turnoverConcentrationScore;
    private BigDecimal continuityScore;
    private BigDecimal ladderIntegrityScore;
    private BigDecimal leaderDriveScore;
    private BigDecimal emotionMatchScore;
    private BigDecimal mainlineStrengthScore;
    private Integer rankNo;
    private String lifecycleStage;
    private String mainlineStatus;
    private String themeRole;
    private String evidenceJson;
    private String riskJson;

    public MainlineThemeFeature getFeature() { return feature; }
    public void setFeature(MainlineThemeFeature feature) { this.feature = feature; }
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
    public BigDecimal getMainlineStrengthScore() { return mainlineStrengthScore; }
    public void setMainlineStrengthScore(BigDecimal mainlineStrengthScore) { this.mainlineStrengthScore = mainlineStrengthScore; }
    public Integer getRankNo() { return rankNo; }
    public void setRankNo(Integer rankNo) { this.rankNo = rankNo; }
    public String getLifecycleStage() { return lifecycleStage; }
    public void setLifecycleStage(String lifecycleStage) { this.lifecycleStage = lifecycleStage; }
    public String getMainlineStatus() { return mainlineStatus; }
    public void setMainlineStatus(String mainlineStatus) { this.mainlineStatus = mainlineStatus; }
    public String getThemeRole() { return themeRole; }
    public void setThemeRole(String themeRole) { this.themeRole = themeRole; }
    public String getEvidenceJson() { return evidenceJson; }
    public void setEvidenceJson(String evidenceJson) { this.evidenceJson = evidenceJson; }
    public String getRiskJson() { return riskJson; }
    public void setRiskJson(String riskJson) { this.riskJson = riskJson; }
}
