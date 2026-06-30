package com.astock.module.pattern.domain.model;

import java.util.List;
import java.util.Map;

public class PatternEngineSupportContext {
    private List<Map<String, Object>> patternBacktestRows;
    private List<Map<String, Object>> riskBindingRows;
    private List<Map<String, Object>> stageMatrixRows;
    private List<Map<String, Object>> ruleConfigRows;

    public List<Map<String, Object>> getPatternBacktestRows() { return patternBacktestRows; }
    public void setPatternBacktestRows(List<Map<String, Object>> patternBacktestRows) { this.patternBacktestRows = patternBacktestRows; }
    public List<Map<String, Object>> getRiskBindingRows() { return riskBindingRows; }
    public void setRiskBindingRows(List<Map<String, Object>> riskBindingRows) { this.riskBindingRows = riskBindingRows; }
    public List<Map<String, Object>> getStageMatrixRows() { return stageMatrixRows; }
    public void setStageMatrixRows(List<Map<String, Object>> stageMatrixRows) { this.stageMatrixRows = stageMatrixRows; }
    public List<Map<String, Object>> getRuleConfigRows() { return ruleConfigRows; }
    public void setRuleConfigRows(List<Map<String, Object>> ruleConfigRows) { this.ruleConfigRows = ruleConfigRows; }

    public boolean hasPatternBacktestRows() {
        return patternBacktestRows != null && !patternBacktestRows.isEmpty();
    }

    public boolean hasRiskBindingRows() {
        return riskBindingRows != null && !riskBindingRows.isEmpty();
    }

    public boolean hasStageMatrixRows() {
        return stageMatrixRows != null && !stageMatrixRows.isEmpty();
    }
}
