package com.astock.module.mainline.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class MainlineThemeFeature {
    private LocalDate tradeDate;
    private String marketScope;
    private String themeCode;
    private String themeName;
    private String themeType;
    private BigDecimal pctChange;
    private BigDecimal limitUpCount;
    private BigDecimal stockCount;
    private BigDecimal turnoverAmount;
    private BigDecimal turnoverRatio;
    private BigDecimal continuityDays;
    private BigDecimal maxBoardHeight;
    private BigDecimal leaderCount;
    private BigDecimal leaderDriveRawScore;
    private String emotionStage;
    private Map<String, Object> sourceRow;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public String getThemeCode() { return themeCode; }
    public void setThemeCode(String themeCode) { this.themeCode = themeCode; }
    public String getThemeName() { return themeName; }
    public void setThemeName(String themeName) { this.themeName = themeName; }
    public String getThemeType() { return themeType; }
    public void setThemeType(String themeType) { this.themeType = themeType; }
    public BigDecimal getPctChange() { return pctChange; }
    public void setPctChange(BigDecimal pctChange) { this.pctChange = pctChange; }
    public BigDecimal getLimitUpCount() { return limitUpCount; }
    public void setLimitUpCount(BigDecimal limitUpCount) { this.limitUpCount = limitUpCount; }
    public BigDecimal getStockCount() { return stockCount; }
    public void setStockCount(BigDecimal stockCount) { this.stockCount = stockCount; }
    public BigDecimal getTurnoverAmount() { return turnoverAmount; }
    public void setTurnoverAmount(BigDecimal turnoverAmount) { this.turnoverAmount = turnoverAmount; }
    public BigDecimal getTurnoverRatio() { return turnoverRatio; }
    public void setTurnoverRatio(BigDecimal turnoverRatio) { this.turnoverRatio = turnoverRatio; }
    public BigDecimal getContinuityDays() { return continuityDays; }
    public void setContinuityDays(BigDecimal continuityDays) { this.continuityDays = continuityDays; }
    public BigDecimal getMaxBoardHeight() { return maxBoardHeight; }
    public void setMaxBoardHeight(BigDecimal maxBoardHeight) { this.maxBoardHeight = maxBoardHeight; }
    public BigDecimal getLeaderCount() { return leaderCount; }
    public void setLeaderCount(BigDecimal leaderCount) { this.leaderCount = leaderCount; }
    public BigDecimal getLeaderDriveRawScore() { return leaderDriveRawScore; }
    public void setLeaderDriveRawScore(BigDecimal leaderDriveRawScore) { this.leaderDriveRawScore = leaderDriveRawScore; }
    public String getEmotionStage() { return emotionStage; }
    public void setEmotionStage(String emotionStage) { this.emotionStage = emotionStage; }
    public Map<String, Object> getSourceRow() { return sourceRow; }
    public void setSourceRow(Map<String, Object> sourceRow) { this.sourceRow = sourceRow; }
}
