package com.astock.module.backtest.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class BacktestReplaySample {
    private Long sampleId;
    private LocalDate sampleDate;
    private String marketScope;
    private String stageCode;
    private String patternCode;
    private String stockCode;
    private String stockName;
    private String mainlineCode;
    private String mainlineName;
    private BigDecimal signalScore;
    private BigDecimal riskScore;
    private String riskAction;
    private BigDecimal future1dReturn;
    private BigDecimal future3dReturn;
    private BigDecimal future5dReturn;
    private BigDecimal future10dReturn;
    private BigDecimal maxDrawdown;
    private Map<String, Object> sampleRow;
    private Map<String, Object> signalRow;
    private Map<String, Object> riskRow;

    public Long getSampleId() { return sampleId; }
    public void setSampleId(Long sampleId) { this.sampleId = sampleId; }
    public LocalDate getSampleDate() { return sampleDate; }
    public void setSampleDate(LocalDate sampleDate) { this.sampleDate = sampleDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public String getStageCode() { return stageCode; }
    public void setStageCode(String stageCode) { this.stageCode = stageCode; }
    public String getPatternCode() { return patternCode; }
    public void setPatternCode(String patternCode) { this.patternCode = patternCode; }
    public String getStockCode() { return stockCode; }
    public void setStockCode(String stockCode) { this.stockCode = stockCode; }
    public String getStockName() { return stockName; }
    public void setStockName(String stockName) { this.stockName = stockName; }
    public String getMainlineCode() { return mainlineCode; }
    public void setMainlineCode(String mainlineCode) { this.mainlineCode = mainlineCode; }
    public String getMainlineName() { return mainlineName; }
    public void setMainlineName(String mainlineName) { this.mainlineName = mainlineName; }
    public BigDecimal getSignalScore() { return signalScore; }
    public void setSignalScore(BigDecimal signalScore) { this.signalScore = signalScore; }
    public BigDecimal getRiskScore() { return riskScore; }
    public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }
    public String getRiskAction() { return riskAction; }
    public void setRiskAction(String riskAction) { this.riskAction = riskAction; }
    public BigDecimal getFuture1dReturn() { return future1dReturn; }
    public void setFuture1dReturn(BigDecimal future1dReturn) { this.future1dReturn = future1dReturn; }
    public BigDecimal getFuture3dReturn() { return future3dReturn; }
    public void setFuture3dReturn(BigDecimal future3dReturn) { this.future3dReturn = future3dReturn; }
    public BigDecimal getFuture5dReturn() { return future5dReturn; }
    public void setFuture5dReturn(BigDecimal future5dReturn) { this.future5dReturn = future5dReturn; }
    public BigDecimal getFuture10dReturn() { return future10dReturn; }
    public void setFuture10dReturn(BigDecimal future10dReturn) { this.future10dReturn = future10dReturn; }
    public BigDecimal getMaxDrawdown() { return maxDrawdown; }
    public void setMaxDrawdown(BigDecimal maxDrawdown) { this.maxDrawdown = maxDrawdown; }
    public Map<String, Object> getSampleRow() { return sampleRow; }
    public void setSampleRow(Map<String, Object> sampleRow) { this.sampleRow = sampleRow; }
    public Map<String, Object> getSignalRow() { return signalRow; }
    public void setSignalRow(Map<String, Object> signalRow) { this.signalRow = signalRow; }
    public Map<String, Object> getRiskRow() { return riskRow; }
    public void setRiskRow(Map<String, Object> riskRow) { this.riskRow = riskRow; }
}
