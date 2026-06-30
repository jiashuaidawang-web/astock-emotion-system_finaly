package com.astock.module.leader.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class LeaderCandidateFeature {
    private LocalDate tradeDate;
    private String marketScope;
    private String stockCode;
    private String stockName;
    private String sectorCode;
    private String sectorName;
    private String mainlineCode;
    private String mainlineName;
    private BigDecimal pctChange;
    private BigDecimal turnoverAmount;
    private BigDecimal turnoverRate;
    private BigDecimal volumeRatio;
    private BigDecimal boardHeight;
    private BigDecimal maxBoardHeight;
    private Boolean limitUp;
    private Boolean brokenBoard;
    private BigDecimal mainlineStrengthScore;
    private BigDecimal sectorStrengthScore;
    private BigDecimal negativeRawScore;
    private Map<String, Object> sourceRow;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public String getStockCode() { return stockCode; }
    public void setStockCode(String stockCode) { this.stockCode = stockCode; }
    public String getStockName() { return stockName; }
    public void setStockName(String stockName) { this.stockName = stockName; }
    public String getSectorCode() { return sectorCode; }
    public void setSectorCode(String sectorCode) { this.sectorCode = sectorCode; }
    public String getSectorName() { return sectorName; }
    public void setSectorName(String sectorName) { this.sectorName = sectorName; }
    public String getMainlineCode() { return mainlineCode; }
    public void setMainlineCode(String mainlineCode) { this.mainlineCode = mainlineCode; }
    public String getMainlineName() { return mainlineName; }
    public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }
    public BigDecimal getPctChange() { return pctChange; }
    public void setPctChange(BigDecimal pctChange) { this.pctChange = pctChange; }
    public BigDecimal getTurnoverAmount() { return turnoverAmount; }
    public void setTurnoverAmount(BigDecimal turnoverAmount) { this.turnoverAmount = turnoverAmount; }
    public BigDecimal getTurnoverRate() { return turnoverRate; }
    public void setTurnoverRate(BigDecimal turnoverRate) { this.turnoverRate = turnoverRate; }
    public BigDecimal getVolumeRatio() { return volumeRatio; }
    public void setVolumeRatio(BigDecimal volumeRatio) { this.volumeRatio = volumeRatio; }
    public BigDecimal getBoardHeight() { return boardHeight; }
    public void setBoardHeight(BigDecimal boardHeight) { this.boardHeight = boardHeight; }
    public BigDecimal getMaxBoardHeight() { return maxBoardHeight; }
    public void setMaxBoardHeight(BigDecimal maxBoardHeight) { this.maxBoardHeight = maxBoardHeight; }
    public Boolean getLimitUp() { return limitUp; }
    public void setLimitUp(Boolean limitUp) { this.limitUp = limitUp; }
    public Boolean getBrokenBoard() { return brokenBoard; }
    public void setBrokenBoard(Boolean brokenBoard) { this.brokenBoard = brokenBoard; }
    public BigDecimal getMainlineStrengthScore() { return mainlineStrengthScore; }
    public void setMainlineStrengthScore(BigDecimal mainlineStrengthScore) { this.mainlineStrengthScore = mainlineStrengthScore; }
    public BigDecimal getSectorStrengthScore() { return sectorStrengthScore; }
    public void setSectorStrengthScore(BigDecimal sectorStrengthScore) { this.sectorStrengthScore = sectorStrengthScore; }
    public BigDecimal getNegativeRawScore() { return negativeRawScore; }
    public void setNegativeRawScore(BigDecimal negativeRawScore) { this.negativeRawScore = negativeRawScore; }
    public Map<String, Object> getSourceRow() { return sourceRow; }
    public void setSourceRow(Map<String, Object> sourceRow) { this.sourceRow = sourceRow; }
}
