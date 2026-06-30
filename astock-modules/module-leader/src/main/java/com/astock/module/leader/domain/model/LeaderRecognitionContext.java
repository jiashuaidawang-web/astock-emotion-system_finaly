package com.astock.module.leader.domain.model;

import java.util.List;
import java.util.Map;

public class LeaderRecognitionContext {
    private List<Map<String, Object>> previousLeaderRows;
    private List<Map<String, Object>> riskRows;
    private List<Map<String, Object>> patternRows;

    public List<Map<String, Object>> getPreviousLeaderRows() { return previousLeaderRows; }
    public void setPreviousLeaderRows(List<Map<String, Object>> previousLeaderRows) { this.previousLeaderRows = previousLeaderRows; }
    public List<Map<String, Object>> getRiskRows() { return riskRows; }
    public void setRiskRows(List<Map<String, Object>> riskRows) { this.riskRows = riskRows; }
    public List<Map<String, Object>> getPatternRows() { return patternRows; }
    public void setPatternRows(List<Map<String, Object>> patternRows) { this.patternRows = patternRows; }

    public boolean hasPreviousLeaderRows() {
        return previousLeaderRows != null && !previousLeaderRows.isEmpty();
    }

    public boolean hasRiskRows() {
        return riskRows != null && !riskRows.isEmpty();
    }

    public boolean hasPatternRows() {
        return patternRows != null && !patternRows.isEmpty();
    }
}
