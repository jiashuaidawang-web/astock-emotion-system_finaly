package com.astock.module.backtest.application.query;

import java.time.LocalDate;

public class BacktestReportDetailQuery {
    private LocalDate tradeDate;
    private String marketScope;
    private Long reportId;
    private Boolean includeLayerStats;
    private Boolean includeFailureCases;

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public String getMarketScope() { return marketScope; }
    public void setMarketScope(String marketScope) { this.marketScope = marketScope; }

    public Long getReportId() { return reportId; }
    public void setReportId(Long reportId) { this.reportId = reportId; }
    public Boolean getIncludeLayerStats() { return includeLayerStats; }
    public void setIncludeLayerStats(Boolean includeLayerStats) { this.includeLayerStats = includeLayerStats; }
    public Boolean getIncludeFailureCases() { return includeFailureCases; }
    public void setIncludeFailureCases(Boolean includeFailureCases) { this.includeFailureCases = includeFailureCases; }
}
