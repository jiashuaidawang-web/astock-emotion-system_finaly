package com.astock.module.pattern.application.query;

import java.time.LocalDate;

public class PatternConditionPageQuery {
    private LocalDate tradeDate;
    private String marketScope;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
}
