package com.astock.module.risk.domain.model;

import java.util.List;
import java.util.Map;

public class RiskControlContext {
    private List<Map<String, Object>> patternSignalRows;
    private List<Map<String, Object>> dataQualityRows;
    private List<Map<String, Object>> riskActionMatrixRows;

    public List<Map<String, Object>> getPatternSignalRows() { return patternSignalRows; }
    public void setPatternSignalRows(List<Map<String, Object>> patternSignalRows) { this.patternSignalRows = patternSignalRows; }
    public List<Map<String, Object>> getDataQualityRows() { return dataQualityRows; }
    public void setDataQualityRows(List<Map<String, Object>> dataQualityRows) { this.dataQualityRows = dataQualityRows; }
    public List<Map<String, Object>> getRiskActionMatrixRows() { return riskActionMatrixRows; }
    public void setRiskActionMatrixRows(List<Map<String, Object>> riskActionMatrixRows) { this.riskActionMatrixRows = riskActionMatrixRows; }

    public boolean hasPatternSignals() {
        return patternSignalRows != null && !patternSignalRows.isEmpty();
    }

    public boolean hasDataQualityRows() {
        return dataQualityRows != null && !dataQualityRows.isEmpty();
    }

    public boolean hasRiskActionMatrixRows() {
        return riskActionMatrixRows != null && !riskActionMatrixRows.isEmpty();
    }
}
