package com.astock.module.similarity.domain.engine;

import java.time.LocalDate;

public class SimilarityMatchEngineContext {
    private Long taskId;
    private LocalDate tradeDate;
    private String marketScope;
    private Long ruleVersionId;
    private Boolean forceRecalculate;
    private Boolean dataCheckEnabled;
    private Boolean futureLeakageCheckEnabled;
    private String paramJson;

    public Long getTaskId() { return taskId; }
    public void setTaskId(Long taskId) { this.taskId = taskId; }
    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public Long getRuleVersionId() { return ruleVersionId; }
    public void setRuleVersionId(Long ruleVersionId) { this.ruleVersionId = ruleVersionId; }
    public Boolean getForceRecalculate() { return forceRecalculate; }
    public void setForceRecalculate(Boolean forceRecalculate) { this.forceRecalculate = forceRecalculate; }
    public Boolean getDataCheckEnabled() { return dataCheckEnabled; }
    public void setDataCheckEnabled(Boolean dataCheckEnabled) { this.dataCheckEnabled = dataCheckEnabled; }
    public Boolean getFutureLeakageCheckEnabled() { return futureLeakageCheckEnabled; }
    public void setFutureLeakageCheckEnabled(Boolean futureLeakageCheckEnabled) { this.futureLeakageCheckEnabled = futureLeakageCheckEnabled; }
    public String getParamJson() { return paramJson; }
    public void setParamJson(String paramJson) { this.paramJson = paramJson; }
}
