package com.astock.module.backtest.domain.model;

import java.math.BigDecimal;

public class BacktestReplayResult {
    private BacktestReplaySample sample;
    private Boolean signalEffective;
    private Boolean riskVetoed;
    private String replayStatus;
    private String failureType;
    private BigDecimal replayReturn;
    private BigDecimal replayDrawdown;
    private String evidenceJson;
    private String riskJson;

    public BacktestReplaySample getSample() { return sample; }
    public void setSample(BacktestReplaySample sample) { this.sample = sample; }
    public Boolean getSignalEffective() { return signalEffective; }
    public void setSignalEffective(Boolean signalEffective) { this.signalEffective = signalEffective; }
    public Boolean getRiskVetoed() { return riskVetoed; }
    public void setRiskVetoed(Boolean riskVetoed) { this.riskVetoed = riskVetoed; }
    public String getReplayStatus() { return replayStatus; }
    public void setReplayStatus(String replayStatus) { this.replayStatus = replayStatus; }
    public String getFailureType() { return failureType; }
    public void setFailureType(String failureType) { this.failureType = failureType; }
    public BigDecimal getReplayReturn() { return replayReturn; }
    public void setReplayReturn(BigDecimal replayReturn) { this.replayReturn = replayReturn; }
    public BigDecimal getReplayDrawdown() { return replayDrawdown; }
    public void setReplayDrawdown(BigDecimal replayDrawdown) { this.replayDrawdown = replayDrawdown; }
    public String getEvidenceJson() { return evidenceJson; }
    public void setEvidenceJson(String evidenceJson) { this.evidenceJson = evidenceJson; }
    public String getRiskJson() { return riskJson; }
    public void setRiskJson(String riskJson) { this.riskJson = riskJson; }
}
