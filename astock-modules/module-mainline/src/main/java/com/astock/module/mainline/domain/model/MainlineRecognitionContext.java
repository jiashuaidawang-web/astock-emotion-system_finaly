package com.astock.module.mainline.domain.model;

import java.util.List;
import java.util.Map;

public class MainlineRecognitionContext {
    private List<Map<String, Object>> sectorRows;
    private List<Map<String, Object>> leaderRows;
    private List<Map<String, Object>> previousMainlineRows;

    public List<Map<String, Object>> getSectorRows() { return sectorRows; }
    public void setSectorRows(List<Map<String, Object>> sectorRows) { this.sectorRows = sectorRows; }
    public List<Map<String, Object>> getLeaderRows() { return leaderRows; }
    public void setLeaderRows(List<Map<String, Object>> leaderRows) { this.leaderRows = leaderRows; }
    public List<Map<String, Object>> getPreviousMainlineRows() { return previousMainlineRows; }
    public void setPreviousMainlineRows(List<Map<String, Object>> previousMainlineRows) { this.previousMainlineRows = previousMainlineRows; }

    public boolean hasLeaderRows() {
        return leaderRows != null && !leaderRows.isEmpty();
    }

    public boolean hasSectorRows() {
        return sectorRows != null && !sectorRows.isEmpty();
    }

    public boolean hasPreviousMainlineRows() {
        return previousMainlineRows != null && !previousMainlineRows.isEmpty();
    }
}
