package com.astock.module.backtest.domain.model;

public class BacktestFailureCase {
    private BacktestReplayResult replayResult;
    private String failureType;
    private String failureReason;
    private String evidenceJson;

    public BacktestReplayResult getReplayResult() { return replayResult; }
    public void setReplayResult(BacktestReplayResult replayResult) { this.replayResult = replayResult; }
    public String getFailureType() { return failureType; }
    public void setFailureType(String failureType) { this.failureType = failureType; }
    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }
    public String getEvidenceJson() { return evidenceJson; }
    public void setEvidenceJson(String evidenceJson) { this.evidenceJson = evidenceJson; }
}
