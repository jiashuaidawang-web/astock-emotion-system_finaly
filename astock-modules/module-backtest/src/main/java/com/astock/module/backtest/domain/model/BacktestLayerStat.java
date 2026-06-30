package com.astock.module.backtest.domain.model;

import java.math.BigDecimal;

public class BacktestLayerStat {
    private String layerCode;
    private String layerName;
    private Integer sampleCount;
    private Integer effectiveSignalCount;
    private Integer riskVetoCount;
    private BigDecimal winRate;
    private BigDecimal avgReturn;
    private BigDecimal avgDrawdown;
    private BigDecimal profitLossRatio;
    private String evidenceJson;

    public String getLayerCode() { return layerCode; }
    public void setLayerCode(String layerCode) { this.layerCode = layerCode; }
    public String getLayerName() { return layerName; }
    public void setLayerName(String layerName) { this.layerName = layerName; }
    public Integer getSampleCount() { return sampleCount; }
    public void setSampleCount(Integer sampleCount) { this.sampleCount = sampleCount; }
    public Integer getEffectiveSignalCount() { return effectiveSignalCount; }
    public void setEffectiveSignalCount(Integer effectiveSignalCount) { this.effectiveSignalCount = effectiveSignalCount; }
    public Integer getRiskVetoCount() { return riskVetoCount; }
    public void setRiskVetoCount(Integer riskVetoCount) { this.riskVetoCount = riskVetoCount; }
    public BigDecimal getWinRate() { return winRate; }
    public void setWinRate(BigDecimal winRate) { this.winRate = winRate; }
    public BigDecimal getAvgReturn() { return avgReturn; }
    public void setAvgReturn(BigDecimal avgReturn) { this.avgReturn = avgReturn; }
    public BigDecimal getAvgDrawdown() { return avgDrawdown; }
    public void setAvgDrawdown(BigDecimal avgDrawdown) { this.avgDrawdown = avgDrawdown; }
    public BigDecimal getProfitLossRatio() { return profitLossRatio; }
    public void setProfitLossRatio(BigDecimal profitLossRatio) { this.profitLossRatio = profitLossRatio; }
    public String getEvidenceJson() { return evidenceJson; }
    public void setEvidenceJson(String evidenceJson) { this.evidenceJson = evidenceJson; }
}
