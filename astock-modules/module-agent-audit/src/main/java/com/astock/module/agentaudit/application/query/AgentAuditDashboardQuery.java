package com.astock.module.agentaudit.application.query;

import java.time.LocalDate;

public class AgentAuditDashboardQuery {
    private LocalDate tradeDate;
    private LocalDate auditDate;
    private String marketScope;

    public LocalDate getAuditDate() { return auditDate; }
    public void setAuditDate(LocalDate auditDate) { this.auditDate = auditDate; }

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
}
