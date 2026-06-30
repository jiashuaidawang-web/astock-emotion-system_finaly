package com.astock.app.orchestration;

import java.time.LocalDate;

public class EngineBatchRunRequest {
    private LocalDate tradeDate;
    private String marketScope;
    private Long ruleVersionId;
    private Boolean dataCheckEnabled = true;
    private Boolean continueOnFailure = false;
    private Boolean runBacktest = false;
    private Boolean runAgentAudit = true;
    private Boolean rerunRiskAfterPattern = true;
    private String paramJson;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public Long getRuleVersionId() { return ruleVersionId; }
    public void setRuleVersionId(Long ruleVersionId) { this.ruleVersionId = ruleVersionId; }
    public Boolean getDataCheckEnabled() { return dataCheckEnabled; }
    public void setDataCheckEnabled(Boolean dataCheckEnabled) { this.dataCheckEnabled = dataCheckEnabled; }
    public Boolean getContinueOnFailure() { return continueOnFailure; }
    public void setContinueOnFailure(Boolean continueOnFailure) { this.continueOnFailure = continueOnFailure; }
    public Boolean getRunBacktest() { return runBacktest; }
    public void setRunBacktest(Boolean runBacktest) { this.runBacktest = runBacktest; }
    public Boolean getRunAgentAudit() { return runAgentAudit; }
    public void setRunAgentAudit(Boolean runAgentAudit) { this.runAgentAudit = runAgentAudit; }
    public Boolean getRerunRiskAfterPattern() { return rerunRiskAfterPattern; }
    public void setRerunRiskAfterPattern(Boolean rerunRiskAfterPattern) { this.rerunRiskAfterPattern = rerunRiskAfterPattern; }
    public String getParamJson() { return paramJson; }
    public void setParamJson(String paramJson) { this.paramJson = paramJson; }
}
