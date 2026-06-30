package com.astock.module.similarity.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class SimilarityMatchCandidate {
    private Long sampleId;
    private String matchType;
    private LocalDate historicalTradeDate;
    private String historicalStage;
    private BigDecimal marketEnvironmentSimilarityScore;
    private BigDecimal emotionCycleSimilarityScore;
    private BigDecimal themeLeaderSimilarityScore;
    private BigDecimal totalSimilarityScore;
    private List<SimilarityDimensionScore> dimensionScores;
    private String evidenceJson;
    private String riskText;

    public Long getSampleId() { return sampleId; }
    public void setSampleId(Long sampleId) { this.sampleId = sampleId; }
    public String getMatchType() { return matchType; }
    public void setMatchType(String matchType) { this.matchType = matchType; }
    public LocalDate getHistoricalTradeDate() { return historicalTradeDate; }
    public void setHistoricalTradeDate(LocalDate historicalTradeDate) { this.historicalTradeDate = historicalTradeDate; }
    public String getHistoricalStage() { return historicalStage; }
    public void setHistoricalStage(String historicalStage) { this.historicalStage = historicalStage; }
    public BigDecimal getMarketEnvironmentSimilarityScore() { return marketEnvironmentSimilarityScore; }
    public void setMarketEnvironmentSimilarityScore(BigDecimal marketEnvironmentSimilarityScore) { this.marketEnvironmentSimilarityScore = marketEnvironmentSimilarityScore; }
    public BigDecimal getEmotionCycleSimilarityScore() { return emotionCycleSimilarityScore; }
    public void setEmotionCycleSimilarityScore(BigDecimal emotionCycleSimilarityScore) { this.emotionCycleSimilarityScore = emotionCycleSimilarityScore; }
    public BigDecimal getThemeLeaderSimilarityScore() { return themeLeaderSimilarityScore; }
    public void setThemeLeaderSimilarityScore(BigDecimal themeLeaderSimilarityScore) { this.themeLeaderSimilarityScore = themeLeaderSimilarityScore; }
    public BigDecimal getTotalSimilarityScore() { return totalSimilarityScore; }
    public void setTotalSimilarityScore(BigDecimal totalSimilarityScore) { this.totalSimilarityScore = totalSimilarityScore; }
    public List<SimilarityDimensionScore> getDimensionScores() { return dimensionScores; }
    public void setDimensionScores(List<SimilarityDimensionScore> dimensionScores) { this.dimensionScores = dimensionScores; }
    public String getEvidenceJson() { return evidenceJson; }
    public void setEvidenceJson(String evidenceJson) { this.evidenceJson = evidenceJson; }
    public String getRiskText() { return riskText; }
    public void setRiskText(String riskText) { this.riskText = riskText; }
}
