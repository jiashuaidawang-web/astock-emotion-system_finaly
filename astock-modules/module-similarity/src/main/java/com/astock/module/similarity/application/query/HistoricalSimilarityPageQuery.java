package com.astock.module.similarity.application.query;

import java.time.LocalDate;

public class HistoricalSimilarityPageQuery {
    private LocalDate tradeDate;
    private String marketScope;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
}
