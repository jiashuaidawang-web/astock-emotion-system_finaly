package com.astock.common.data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PageDataQualityVO {
    private String pageCode;
    private LocalDate tradeDate;
    private Boolean dataComplete;
    private String dataStatusText;
    private List<DataQualityCheckVO> checks = new ArrayList<>();

    public String getPageCode() { return pageCode; }
    public void setPageCode(String pageCode) { this.pageCode = pageCode; }
    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }
    public Boolean getDataComplete() { return dataComplete; }
    public void setDataComplete(Boolean dataComplete) { this.dataComplete = dataComplete; }
    public String getDataStatusText() { return dataStatusText; }
    public void setDataStatusText(String dataStatusText) { this.dataStatusText = dataStatusText; }
    public List<DataQualityCheckVO> getChecks() { return checks; }
    public void setChecks(List<DataQualityCheckVO> checks) { this.checks = checks; }
}
