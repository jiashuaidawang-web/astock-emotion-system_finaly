package com.astock.module.risk.domain.model;

import java.math.BigDecimal;

public class RiskSignalScore {
    private String riskCode;
    private String riskName;
    private String riskSource;
    private String signalLevel;
    private String riskLevel;
    private BigDecimal riskScore;
    private String riskAction;
    private Boolean oneVoteVeto;
    private String evidenceJson;
    private String riskText;

    public String getRiskCode() { return riskCode; }
    public void setRiskCode(String riskCode) { this.riskCode = riskCode; }
    public String getRiskName() { return riskName; }
    public void setRiskName(String riskName) { this.riskName = riskName; }
    public String getRiskSource() { return riskSource; }
    public void setRiskSource(String riskSource) { this.riskSource = riskSource; }
    public String getSignalLevel() { return signalLevel; }
    public void setSignalLevel(String signalLevel) { this.signalLevel = signalLevel; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    public BigDecimal getRiskScore() { return riskScore; }
    public void setRiskScore(BigDecimal riskScore) { this.riskScore = riskScore; }
    public String getRiskAction() { return riskAction; }
    public void setRiskAction(String riskAction) { this.riskAction = riskAction; }
    public Boolean getOneVoteVeto() { return oneVoteVeto; }
    public void setOneVoteVeto(Boolean oneVoteVeto) { this.oneVoteVeto = oneVoteVeto; }
    public String getEvidenceJson() { return evidenceJson; }
    public void setEvidenceJson(String evidenceJson) { this.evidenceJson = evidenceJson; }
    public String getRiskText() { return riskText; }
    public void setRiskText(String riskText) { this.riskText = riskText; }
}
