package com.astock.module.pattern.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class PatternWatchObject {
    private LocalDate tradeDate;
    private String marketScope;
    private String stockCode;
    private String stockName;
    private String leaderType;
    private String leaderStatus;
    private String watchObjectType;
    private String mainlineCode;
    private String mainlineName;
    private String emotionStage;
    private BigDecimal leaderScore;
    private BigDecimal mainlineStrengthScore;
    private BigDecimal riskScore;
    private String riskLevel;
    private Boolean riskVeto;
    private String riskVetoReason;
    private Boolean patternCalculationAllowed;
    private Map<String, Object> leaderRow;
    private Map<String, Object> mainlineRow;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public String getStockCode() { return stockCode; }
    public void setStockCode(String stockCode) { this.stockCode = stockCode; }
    public String getStockName() { return stockName; }
    public void setStockName(String stockName) { this.stockName = stockName; }
    public String getLeaderType() { return leaderType; }
    public void setLeaderType(String leaderType) { this.leaderType = leaderType; }
    public String getLeaderStatus() { return leaderStatus; }
    public void setLeaderStatus(String leaderStatus) { this.leaderStatus = leaderStatus; }
    public String getWatchObjectType() { return watchObjectType; }
    public void setWatchObjectType(String watchObjectType) { this.watchObjectType = watchObjectType; }
    public String getMainlineCode() { return mainlineCode; }
    public void setMainlineCode(String mainlineCode) { this.mainlineCode = mainlineCode; }
    public String getMainlineName() { return mainlineName; }
    public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }
    public String getEmotionStage() { return emotionStage; }
    public void setEmotionStage(String emotionStage) { this.emotionStage = emotionStage; }
    public BigDecimal getLeaderScore() { return leaderScore; }
    public void setLeaderScore(BigDecimal leaderScore) { this.leaderScore = leaderScore; }
    public BigDecimal getMainlineStrengthScore() { return mainlineStrengthScore; }
    public void setMainlineStrengthScore(BigDecimal mainlineStrengthScore) { this.mainlineStrengthScore = mainlineStrengthScore; }
    public BigDecimal getRiskScore() { return riskScore; }
    public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    public Boolean getRiskVeto() { return riskVeto; }
    public void setRiskVeto(Boolean riskVeto) { this.riskVeto = riskVeto; }
    public String getRiskVetoReason() { return riskVetoReason; }
    public void setRiskVetoReason(String riskVetoReason) { this.riskVetoReason = riskVetoReason; }
    public Boolean getPatternCalculationAllowed() { return patternCalculationAllowed; }
    public void setPatternCalculationAllowed(Boolean patternCalculationAllowed) { this.patternCalculationAllowed = patternCalculationAllowed; }
    public Map<String, Object> getLeaderRow() { return leaderRow; }
    public void setLeaderRow(Map<String, Object> leaderRow) { this.leaderRow = leaderRow; }
    public Map<String, Object> getMainlineRow() { return mainlineRow; }
    public void setMainlineRow(Map<String, Object> mainlineRow) { this.mainlineRow = mainlineRow; }
}
