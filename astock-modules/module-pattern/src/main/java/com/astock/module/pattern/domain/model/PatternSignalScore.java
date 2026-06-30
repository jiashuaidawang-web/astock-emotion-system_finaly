package com.astock.module.pattern.domain.model;

import java.math.BigDecimal;

public class PatternSignalScore {
    private PatternType patternType;
    private PatternWatchObject watchObject;
    private BigDecimal cycleAdmissionScore;
    private BigDecimal mainlineValidScore;
    private BigDecimal leaderPositionScore;
    private BigDecimal triggerScore;
    private BigDecimal backtestSupportScore;
    private BigDecimal manualCorrectionScore;
    private BigDecimal patternConditionScore;
    private Boolean riskVeto;
    private String riskVetoReason;
    private Boolean invalidated;
    private String invalidatedReason;
    private String conditionStatus;
    private Boolean allowConditionMetDisplay;
    private String evidenceJson;
    private String riskJson;

    public PatternType getPatternType() { return patternType; }
    public void setPatternType(PatternType patternType) { this.patternType = patternType; }
    public PatternWatchObject getWatchObject() { return watchObject; }
    public void setWatchObject(PatternWatchObject watchObject) { this.watchObject = watchObject; }
    public BigDecimal getCycleAdmissionScore() { return cycleAdmissionScore; }
    public void setCycleAdmissionScore(BigDecimal cycleAdmissionScore) { this.cycleAdmissionScore = cycleAdmissionScore; }
    public BigDecimal getMainlineValidScore() { return mainlineValidScore; }
    public void setMainlineValidScore(BigDecimal mainlineValidScore) { this.mainlineValidScore = mainlineValidScore; }
    public BigDecimal getLeaderPositionScore() { return leaderPositionScore; }
    public void setLeaderPositionScore(BigDecimal leaderPositionScore) { this.leaderPositionScore = leaderPositionScore; }
    public BigDecimal getTriggerScore() { return triggerScore; }
    public void setTriggerScore(BigDecimal triggerScore) { this.triggerScore = triggerScore; }
    public BigDecimal getBacktestSupportScore() { return backtestSupportScore; }
    public void setBacktestSupportScore(BigDecimal backtestSupportScore) { this.backtestSupportScore = backtestSupportScore; }
    public BigDecimal getManualCorrectionScore() { return manualCorrectionScore; }
    public void setManualCorrectionScore(BigDecimal manualCorrectionScore) { this.manualCorrectionScore = manualCorrectionScore; }
    public BigDecimal getPatternConditionScore() { return patternConditionScore; }
    public void setPatternConditionScore(BigDecimal patternConditionScore) { this.patternConditionScore = patternConditionScore; }
    public Boolean getRiskVeto() { return riskVeto; }
    public void setRiskVeto(Boolean riskVeto) { this.riskVeto = riskVeto; }
    public String getRiskVetoReason() { return riskVetoReason; }
    public void setRiskVetoReason(String riskVetoReason) { this.riskVetoReason = riskVetoReason; }
    public Boolean getInvalidated() { return invalidated; }
    public void setInvalidated(Boolean invalidated) { this.invalidated = invalidated; }
    public String getInvalidatedReason() { return invalidatedReason; }
    public void setInvalidatedReason(String invalidatedReason) { this.invalidatedReason = invalidatedReason; }
    public String getConditionStatus() { return conditionStatus; }
    public void setConditionStatus(String conditionStatus) { this.conditionStatus = conditionStatus; }
    public Boolean getAllowConditionMetDisplay() { return allowConditionMetDisplay; }
    public void setAllowConditionMetDisplay(Boolean allowConditionMetDisplay) { this.allowConditionMetDisplay = allowConditionMetDisplay; }
    public String getEvidenceJson() { return evidenceJson; }
    public void setEvidenceJson(String evidenceJson) { this.evidenceJson = evidenceJson; }
    public String getRiskJson() { return riskJson; }
    public void setRiskJson(String riskJson) { this.riskJson = riskJson; }
}
