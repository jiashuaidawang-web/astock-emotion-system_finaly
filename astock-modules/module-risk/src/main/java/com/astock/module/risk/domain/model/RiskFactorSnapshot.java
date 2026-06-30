package com.astock.module.risk.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class RiskFactorSnapshot {
    private LocalDate tradeDate;
    private String marketScope;
    private String emotionStage;
    private BigDecimal emotionStageConfidence;
    private BigDecimal lossEffectScore;
    private BigDecimal limitDownPressureScore;
    private BigDecimal breakBoardPressureScore;
    private BigDecimal leaderNegativeFeedbackScore;
    private BigDecimal mainlineDecayScore;
    private BigDecimal indexFundRiskScore;
    private BigDecimal dataIntegrityRiskScore;
    private Map<String, Object> emotionRow;
    private Map<String, Object> marketRow;
    private Map<String, Object> limitEcoRow;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public String getEmotionStage() { return emotionStage; }
    public void setEmotionStage(String emotionStage) { this.emotionStage = emotionStage; }
    public BigDecimal getEmotionStageConfidence() { return emotionStageConfidence; }
    public void setEmotionStageConfidence(BigDecimal emotionStageConfidence) { this.emotionStageConfidence = emotionStageConfidence; }
    public BigDecimal getLossEffectScore() { return lossEffectScore; }
    public void setLossEffectScore(BigDecimal lossEffectScore) { this.lossEffectScore = lossEffectScore; }
    public BigDecimal getLimitDownPressureScore() { return limitDownPressureScore; }
    public void setLimitDownPressureScore(BigDecimal limitDownPressureScore) { this.limitDownPressureScore = limitDownPressureScore; }
    public BigDecimal getBreakBoardPressureScore() { return breakBoardPressureScore; }
    public void setBreakBoardPressureScore(BigDecimal breakBoardPressureScore) { this.breakBoardPressureScore = breakBoardPressureScore; }
    public BigDecimal getLeaderNegativeFeedbackScore() { return leaderNegativeFeedbackScore; }
    public void setLeaderNegativeFeedbackScore(BigDecimal leaderNegativeFeedbackScore) { this.leaderNegativeFeedbackScore = leaderNegativeFeedbackScore; }
    public BigDecimal getMainlineDecayScore() { return mainlineDecayScore; }
    public void setMainlineDecayScore(BigDecimal mainlineDecayScore) { this.mainlineDecayScore = mainlineDecayScore; }
    public BigDecimal getIndexFundRiskScore() { return indexFundRiskScore; }
    public void setIndexFundRiskScore(BigDecimal indexFundRiskScore) { this.indexFundRiskScore = indexFundRiskScore; }
    public BigDecimal getDataIntegrityRiskScore() { return dataIntegrityRiskScore; }
    public void setDataIntegrityRiskScore(BigDecimal dataIntegrityRiskScore) { this.dataIntegrityRiskScore = dataIntegrityRiskScore; }
    public Map<String, Object> getEmotionRow() { return emotionRow; }
    public void setEmotionRow(Map<String, Object> emotionRow) { this.emotionRow = emotionRow; }
    public Map<String, Object> getMarketRow() { return marketRow; }
    public void setMarketRow(Map<String, Object> marketRow) { this.marketRow = marketRow; }
    public Map<String, Object> getLimitEcoRow() { return limitEcoRow; }
    public void setLimitEcoRow(Map<String, Object> limitEcoRow) { this.limitEcoRow = limitEcoRow; }
}
