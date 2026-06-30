package com.astock.module.emotion.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class EmotionMarketFeature {
    private LocalDate tradeDate;
    private String marketScope;
    private BigDecimal marketBreadthScore;
    private BigDecimal profitEffectScore;
    private BigDecimal lossEffectScore;
    private BigDecimal limitUpEcoScore;
    private BigDecimal limitDownPressureScore;
    private BigDecimal ladderHeightScore;
    private BigDecimal breakBoardPressureScore;
    private BigDecimal turnoverHeatScore;
    private Map<String, Object> marketRow;
    private Map<String, Object> limitEcoRow;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public BigDecimal getMarketBreadthScore() { return marketBreadthScore; }
    public void setMarketBreadthScore(BigDecimal marketBreadthScore) { this.marketBreadthScore = marketBreadthScore; }
    public BigDecimal getProfitEffectScore() { return profitEffectScore; }
    public void setProfitEffectScore(BigDecimal profitEffectScore) { this.profitEffectScore = profitEffectScore; }
    public BigDecimal getLossEffectScore() { return lossEffectScore; }
    public void setLossEffectScore(BigDecimal lossEffectScore) { this.lossEffectScore = lossEffectScore; }
    public BigDecimal getLimitUpEcoScore() { return limitUpEcoScore; }
    public void setLimitUpEcoScore(BigDecimal limitUpEcoScore) { this.limitUpEcoScore = limitUpEcoScore; }
    public BigDecimal getLimitDownPressureScore() { return limitDownPressureScore; }
    public void setLimitDownPressureScore(BigDecimal limitDownPressureScore) { this.limitDownPressureScore = limitDownPressureScore; }
    public BigDecimal getLadderHeightScore() { return ladderHeightScore; }
    public void setLadderHeightScore(BigDecimal ladderHeightScore) { this.ladderHeightScore = ladderHeightScore; }
    public BigDecimal getBreakBoardPressureScore() { return breakBoardPressureScore; }
    public void setBreakBoardPressureScore(BigDecimal breakBoardPressureScore) { this.breakBoardPressureScore = breakBoardPressureScore; }
    public BigDecimal getTurnoverHeatScore() { return turnoverHeatScore; }
    public void setTurnoverHeatScore(BigDecimal turnoverHeatScore) { this.turnoverHeatScore = turnoverHeatScore; }
    public Map<String, Object> getMarketRow() { return marketRow; }
    public void setMarketRow(Map<String, Object> marketRow) { this.marketRow = marketRow; }
    public Map<String, Object> getLimitEcoRow() { return limitEcoRow; }
    public void setLimitEcoRow(Map<String, Object> limitEcoRow) { this.limitEcoRow = limitEcoRow; }
}
