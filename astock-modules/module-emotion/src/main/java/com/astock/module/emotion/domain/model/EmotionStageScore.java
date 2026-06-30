package com.astock.module.emotion.domain.model;

import java.math.BigDecimal;

public class EmotionStageScore {
    private EmotionStageType stageType;
    private BigDecimal factorPercentileMatchScore;
    private BigDecimal historicalSampleSimilarityScore;
    private BigDecimal stagePathMatchScore;
    private BigDecimal followingValidationScore;
    private BigDecimal manualSampleCorrectionScore;
    private BigDecimal stageScore;
    private Integer rankNo;
    private String evidenceText;
    private String riskText;

    public EmotionStageType getStageType() { return stageType; }
    public void setStageType(EmotionStageType stageType) { this.stageType = stageType; }
    public BigDecimal getFactorPercentileMatchScore() { return factorPercentileMatchScore; }
    public void setFactorPercentileMatchScore(BigDecimal factorPercentileMatchScore) { this.factorPercentileMatchScore = factorPercentileMatchScore; }
    public BigDecimal getHistoricalSampleSimilarityScore() { return historicalSampleSimilarityScore; }
    public void setHistoricalSampleSimilarityScore(BigDecimal historicalSampleSimilarityScore) { this.historicalSampleSimilarityScore = historicalSampleSimilarityScore; }
    public BigDecimal getStagePathMatchScore() { return stagePathMatchScore; }
    public void setStagePathMatchScore(BigDecimal stagePathMatchScore) { this.stagePathMatchScore = stagePathMatchScore; }
    public BigDecimal getFollowingValidationScore() { return followingValidationScore; }
    public void setFollowingValidationScore(BigDecimal followingValidationScore) { this.followingValidationScore = followingValidationScore; }
    public BigDecimal getManualSampleCorrectionScore() { return manualSampleCorrectionScore; }
    public void setManualSampleCorrectionScore(BigDecimal manualSampleCorrectionScore) { this.manualSampleCorrectionScore = manualSampleCorrectionScore; }
    public BigDecimal getStageScore() { return stageScore; }
    public void setStageScore(BigDecimal stageScore) { this.stageScore = stageScore; }
    public Integer getRankNo() { return rankNo; }
    public void setRankNo(Integer rankNo) { this.rankNo = rankNo; }
    public String getEvidenceText() { return evidenceText; }
    public void setEvidenceText(String evidenceText) { this.evidenceText = evidenceText; }
    public String getRiskText() { return riskText; }
    public void setRiskText(String riskText) { this.riskText = riskText; }
}
