package com.astock.module.leader.domain.model;

import java.math.BigDecimal;

public class LeaderScore {
    private LeaderCandidateFeature feature;
    private BigDecimal recognitionScore;
    private BigDecimal mainlineRelationScore;
    private BigDecimal driveScore;
    private BigDecimal strengthScore;
    private BigDecimal supportScore;
    private BigDecimal continuityScore;
    private BigDecimal riskFeedbackScore;
    private BigDecimal negativeFeedbackScore;
    private BigDecimal leaderScore;
    private Integer rankNo;
    private String leaderType;
    private String leaderStatus;
    private String evidenceJson;
    private String riskJson;

    public LeaderCandidateFeature getFeature() { return feature; }
    public void setFeature(LeaderCandidateFeature feature) { this.feature = feature; }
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
    public BigDecimal getRiskFeedbackScore() { return riskFeedbackScore; }
    public void setRiskFeedbackScore(BigDecimal riskFeedbackScore) { this.riskFeedbackScore = riskFeedbackScore; }
    public BigDecimal getNegativeFeedbackScore() { return negativeFeedbackScore; }
    public void setNegativeFeedbackScore(BigDecimal negativeFeedbackScore) { this.negativeFeedbackScore = negativeFeedbackScore; }
    public BigDecimal getLeaderScore() { return leaderScore; }
    public void setLeaderScore(BigDecimal leaderScore) { this.leaderScore = leaderScore; }
    public Integer getRankNo() { return rankNo; }
    public void setRankNo(Integer rankNo) { this.rankNo = rankNo; }
    public String getLeaderType() { return leaderType; }
    public void setLeaderType(String leaderType) { this.leaderType = leaderType; }
    public String getLeaderStatus() { return leaderStatus; }
    public void setLeaderStatus(String leaderStatus) { this.leaderStatus = leaderStatus; }
    public String getEvidenceJson() { return evidenceJson; }
    public void setEvidenceJson(String evidenceJson) { this.evidenceJson = evidenceJson; }
    public String getRiskJson() { return riskJson; }
    public void setRiskJson(String riskJson) { this.riskJson = riskJson; }
}
