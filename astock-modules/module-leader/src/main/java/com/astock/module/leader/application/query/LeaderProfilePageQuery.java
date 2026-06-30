package com.astock.module.leader.application.query;

import java.time.LocalDate;

public class LeaderProfilePageQuery {
    private LocalDate tradeDate;
    private String marketScope;
    private String stockCode;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }
    public String getStockCode() { return stockCode; }
    public void setStockCode(String stockCode) { this.stockCode = stockCode; }
}
