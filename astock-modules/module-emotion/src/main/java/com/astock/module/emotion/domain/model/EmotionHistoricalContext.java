package com.astock.module.emotion.domain.model;

import java.util.List;
import java.util.Map;

public class EmotionHistoricalContext {
    private List<Map<String, Object>> historicalCycleSamples;
    private List<Map<String, Object>> cycleSampleConfirms;
    private List<Map<String, Object>> manualStageAdjustments;
    private List<Map<String, Object>> recentStageTransitions;

    public List<Map<String, Object>> getHistoricalCycleSamples() { return historicalCycleSamples; }
    public void setHistoricalCycleSamples(List<Map<String, Object>> historicalCycleSamples) { this.historicalCycleSamples = historicalCycleSamples; }
    public List<Map<String, Object>> getCycleSampleConfirms() { return cycleSampleConfirms; }
    public void setCycleSampleConfirms(List<Map<String, Object>> cycleSampleConfirms) { this.cycleSampleConfirms = cycleSampleConfirms; }
    public List<Map<String, Object>> getManualStageAdjustments() { return manualStageAdjustments; }
    public void setManualStageAdjustments(List<Map<String, Object>> manualStageAdjustments) { this.manualStageAdjustments = manualStageAdjustments; }
    public List<Map<String, Object>> getRecentStageTransitions() { return recentStageTransitions; }
    public void setRecentStageTransitions(List<Map<String, Object>> recentStageTransitions) { this.recentStageTransitions = recentStageTransitions; }

    public boolean hasHistoricalSamples() {
        return historicalCycleSamples != null && !historicalCycleSamples.isEmpty();
    }

    public boolean hasConfirmedSamples() {
        return cycleSampleConfirms != null && !cycleSampleConfirms.isEmpty();
    }

    public boolean hasManualAdjustments() {
        return manualStageAdjustments != null && !manualStageAdjustments.isEmpty();
    }

    public boolean hasRecentTransitions() {
        return recentStageTransitions != null && !recentStageTransitions.isEmpty();
    }
}
